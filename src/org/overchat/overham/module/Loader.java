/**
 * 
 */
package org.overchat.overham.module;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ClassLoader;
import java.net.URL;

import org.overchat.overham.module.interfaces.Module;

/**
 * @author david.palmer
 *
 */

public class Loader extends ClassLoader {
	protected URL urlBase;	
	public boolean printLoadMessages = true;
	/**
	 * 
	 */
	public Loader() {
		// TODO Auto-generated constructor stub
	}

	//@Override
	//public synchronized Class loadClass(String className, boolean resolveIt) 
    //     throws ClassNotFoundException { 
    //     Class result; 
    //     byte classData[]; 
    //     System.out.println(" >>>>>> Load class : "+className); 
    //     /* Check our local cache of classes */ 
    //     result = (Class)classes.get(className); 
    //     if (result != null) { 
    //         System.out.println(" >>>>>> returning cached result."); 
    //         return result;
	//}
	
	@SuppressWarnings("unchecked")
	protected Class<Module> loadClass(String name, boolean resolve) throws ClassCastException {
	Class<Module> c;
	SecurityManager sm = System.getSecurityManager();

	// Step 1 -- Check for a previously loaded class
	c = this.findClass(name); // Should be findLoadedClass
	if (c != null)
		return c;
		
	// Step 2 -- Check to make sure that we can access this class
	if (sm != null) {
		int i = name.lastIndexOf('.');
		if (i >= 0)
			sm.checkPackageAccess(name.substring(0, i));
	}

	// Step 3 -- Check for system class first
	try {
		// In 1.2 only, defer to another class loader if available
		if (this.getParent() != null)
			c = (Class<Module>) this.getParent().loadClass(name);
		else

		// Call this method in both 1.1 and 1.2
	    		c = (Class<Module>) this.findSystemClass(name);

		if (c != null)
			return c;
	} catch (ClassNotFoundException cnfe) {
	    // Not a system class, simply continue
	}

	// Step 4 -- Check to make sure that we can define this class
	if (sm != null) {
		int i = name.lastIndexOf('.');
		if (i >= 0)
			sm.checkPackageDefinition(name.substring(0, i));
	}

	// Step 5 -- Read in the class file
	byte data[] = lookupData(name);

	// Step 6 and 7 -- Define the class from the data; this also
	//		 passes the data through the bytecode verifier
	c = (Class<Module>) defineClass(name, data, 0, data.length);

	// Step 8 -- Resolve the internal references of the class
	if (resolve)
		resolveClass(c);

	return c;
	}
	


	private byte[] lookupData(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	public Loader(String base, ClassLoader parent) {
		super(parent);
		try {
			if (!(base.endsWith("/")))
				base = base + "/";
			urlBase = new URL(base);
		} catch (Exception e) {
			throw new IllegalArgumentException(base);
		}
	}

	byte[] getClassBytes(InputStream is) {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		BufferedInputStream bis = new BufferedInputStream(is);
		boolean eof = false;
		while (!eof) {
			try {
				int i = bis.read();
				if (i == -1)
					eof = true;
				else baos.write(i);
			} catch (IOException e) {
				return null;
			}
		}
		return baos.toByteArray();
	}

	protected Class<Module> findClass(String name) throws ClassCastException {
		String urlName = name.replace('.', '/');
		byte buf[];
		Class<Module> cl;

		SecurityManager sm = System.getSecurityManager();
		if (sm != null) {
			int i = name.lastIndexOf('.');
			if (i >= 0)
				sm.checkPackageDefinition(name.substring(0, i));
		}
		try {
			URL url = new URL(urlBase, urlName + ".class");
			if (printLoadMessages)
				System.out.println("Loading " + url);
			InputStream is = url.openConnection().getInputStream();
			buf = getClassBytes(is);
			cl = (Class<Module>) this.defineClass(name, buf, 0, buf.length, null);
			return cl;
		} catch (Exception e) {
			System.out.println("Can't load " + name + ": " + e);
			return null;
		}
	}
}