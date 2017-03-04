/*
 * OverHam; An object-orientated ham radio math and tool library
 * Copyright (c) 2015-2017, Duncan Ross Palmer (2E0EOL),
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *     * Redistributions of source code must retain the above copyright notice,
 *       this list of conditions and the following disclaimer.
 *
 *     * Redistributions in binary form must reproduce the above copyright
 *       notice, this list of conditions and the following disclaimer in the
 *       documentation and/or other materials provided with the distribution.
 *
 *     * Neither the name of the Daybo Logic nor the names of its contributors
 *       may be used to endorse or promote products derived from this software
 *       without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 */

package org.overchat.overham.modules;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.*;

import org.overchat.overham.Server;
import org.overchat.overham.module.Base;
import org.overchat.overham.module.interfaces.Module;

/**
 * This is the Band module.
 *
 * @author duncan.palmer
 */
public class Band extends Base implements Module {

	protected Long uptime() {
		Long uptime = new Long((java.lang.System.currentTimeMillis() - this.owner.getStartTime())/ 1000L);
		return uptime;
	}

	protected List<String> modules() {
		return this.owner.modules();
	}

	protected JSONObject userUptime(JSONObject output) {
		Long uptime = this.uptime();
		HashMap<String,Long> data = new HashMap<String,Long>();
		data.put("seconds", uptime);
		output.accumulate("data", data);
		return output;
	}

	protected JSONObject userModules(JSONObject output) {
		List<String> modules = this.modules();
		output.accumulate("data", modules);
		return output;
	}

	@Override
	public JSONObject call(String methodName, Map<String, String> requestParams) {
		JSONObject jsonObject = new JSONObject();
		if (methodName.equals("uptime")) {
			return this.userUptime(jsonObject);
		} else if (methodName.equals("modules")) {
			return this.userModules(jsonObject);
		} else {
			return this.noSuchCall(jsonObject);
		}
	}

	@Override
	public void init(Server server) {
		super.init(server);
		this.userMethodMap.put("modules", null);
		this.userMethodMap.put("uptime", null);
	}
}
#!/usr/bin/perl
#
# OverHam; An object-orientated ham radio math and tool library
# Copyright (c) 2015, David Duncan Ross Palmer (2E0EOL), Daybo Logic
# All rights reserved.
#
# Redistribution and use in source and binary forms, with or without
# modification, are permitted provided that the following conditions are met:
#
#     * Redistributions of source code must retain the above copyright notice,
#       this list of conditions and the following disclaimer.
#
#     * Redistributions in binary form must reproduce the above copyright
#       notice, this list of conditions and the following disclaimer in the
#       documentation and/or other materials provided with the distribution.
#
#     * Neither the name of the Daybo Logic nor the names of its contributors
#       may be used to endorse or promote products derived from this software
#       without specific prior written permission.
#
# THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
# AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
# IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
# ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE
# LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
# CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
# SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
# INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
# CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
# ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
# POSSIBILITY OF SUCH DAMAGE.

=head1 NAME

Ham::Band - Information about amateur bands

=head1 SYNOPSIS

  use Ham::Band;

  my $bandObj = Ham::Band->new(
    db => Ham::DB->new(logger => $logger),
    logger => $logger,
  );

  my @bandIdList = $bandObj->search(country => 'GB', logger => $logger);
  foreach my $bandId (@bandIdList) {
    my $band = $bandObj->lookup($bandId);
    next unless ($band);

    printf(
      "Band name: %s, country: %s, %u-%u Hz\n",
      $band->name, $band->country, $band->lower, $band->upper,
    );
  }

=head1 DESCRIPTION

This object provides access to a static database consisting of all known
amateur bands, worldwide, and the schedule for the maximum power available
to licence holders on those bands, and any other data we can provide.

This information is a rapidly changing resouce, and users are encouraged
to report any discrepencies to the authors, and it possible, provide patches.

=cut

package Ham::Band;
use Moose;
use DBI;
use Data::Dumper;

use strict;
use warnings;

extends 'Ham::Base';

=head1 ATTRIBUTES

=over

=item C<id>

The id uniquely identifies a specific band, and is not typically useful
to the user of the library.  This will be zero until C<lookup> is called.
You should not change this value.

=cut

has     'id'       => (
	'required' => 1,
	'is'       => 'ro',
	'isa'      => 'Int',
	'default'  => 0,
);

=item C<lower>
=item C<upper>

The range of the band in Hz
The value will be zero until C<lookup> is called.

=cut

has ['lower', 'upper'] => (
	'required'     => 1,
	'is'           => 'ro',
	'isa'          => 'Int',
	'default'      => 0,
);

=item C<name>

The name of the band (currently only in English)
This will be an empty string until C<lookup> is called.

=cut

has     'name'         => (
	'required'     => 1,
	'is'           => 'ro',
	'isa'          => 'Str',
	'default'      => ''
);

=item C<country>

The country code associated with the band.  For example, GB.
This wil be an empty string until C<lookup> is called.

=cut

has     'country'      => (
	'required'     => 1,
	'is'           => 'ro',
	'isa'          => 'Str',
	'default'      => ''
);

=item C<db>

The db handle is a reference to the C<Ham::DB> object which some calls will require.
TODO: Should we move into the base object?

=cut

has     'db'       => (
	'required' => 0,
	'is'       => 'ro',
	'isa'      => 'Maybe[Ham::DB]',
);

=back

=cut

use overload
	'""' => 'toString';

=head1 METHODS

=over

=item C<isAmateur>

The C<isAmateur> method returns zero if the current band is not an amateur band,
or C<lookup> has not been called.

nb. at time of writing, everything in the database is amateur -- therefore this
is a synonym of C<isValid>

=cut

sub isAmateur {
	my ($self) = @_;
	#return $self->isValid();
	return 1; # All known bands are amateur
}

=item C<isValid>

The C<isValid> method returns zero if the band is not in the database, or if it fails
some basic sanity checking, which is subject to change.

=cut

sub isValid {
	my ($self) = @_;
	my ($ref, $isValid);

	$self->logger->debug('Looking up id %u in bands table', $self->id);
	$ref = $self->db->fetchOne('SELECT id FROM bands WHERE id = ?', $self->id);

	$self->logger->trace(Dumper $ref);

	return ($ref->{id}) ? (1) : (0);
}

=item C<toString>

This method always returns the current, legal C<value>, which must be a Band, and must be printable.
See notes on C<value>.

If the value is not printable, or does not appear to be a Band, in the Q[A-Z]{2} format,
the method will return an empty string.

=cut

sub toString {
	my ($self) = @_;
	return $self->name;
}

=item C<search>

Find a band id, which may be passed to C<lookup>, given a set of criteria.
Zero is returned on failure to find such a band.

The following criteria are recognized:

  * id; you probably don't know this, but if you do, it's a shortcut.
    This is provided to avoid special handling in client code.  Clearly
    you are shortcutting and the id you provided, will be returned, provided
    other criteria don't conflict, and the id exists in the database.

  * country; A two-character country-code.  If you do not specify this, but
    specify C<hz> instead, bands from multiple countries may be returned.
    If specified alone, all bands fron a country will be returned.

  * hz; The frequency in Hz; we know the upper and lower frequency limits
    of the bands, so this is a good critereon.

=cut

sub search {
	my ($self, %criteria) = @_;
	my (@answer, $q, @additional);

	$self->die('Must have db') unless ($self->db);

	# FIXME: Secondary bindings don't work, evil bug somewhere, maybe in DB layer or lower-level DBD?
	# TODO: Create a proper query builder
	# TODO: Use bound params for security
	$q = 'SELECT b.id FROM bands b, bandLimits l WHERE b.bandLimit = l.id ';
	$q .= 'AND ' if ($criteria{id} or $criteria{country} or $criteria{hz});
	if ($criteria{country}) {
		push(@additional, "b.country = \'$criteria{country}\'");
	}
	if ($criteria{id}) {
		push(@additional, "b.id = $criteria{id}");
	}
	if ($criteria{hz}) {
		push(@additional, "l.upper >= $criteria{hz}");
		push(@additional, "l.lower <= $criteria{hz}");
	}

	$q .= join(' AND ', @additional);
	if (my $resultSet = $self->db->query($q)) {
		while (my $result = $resultSet->subsequent()) {
			push(@answer, $result->{id});
		}
	}

	return @answer;
}

=item C<lookup>

This method is the primary function of concern to users of the package.
Is takes an optional Band, which is a integer, not an object, and looks
up the information is the database, connecting if necessary.

If a Band is not supplied, the attribute C<id> is used instead.
If neither is specified, the method calls object C<die>.

The return value is a new instance of the Band package.

The id of the band is subject to change between releases, and you should
therefore call the C<search> method first.

=cut

sub lookup {
	my ($self, $id) = @_;
	my ($bandInfo, $newObj);

	$id = $self->id unless ($id);
	$self->die('band id not specified') unless ($id);
	$self->die('Database required for lookup') unless ($self->db);

	$bandInfo = $self->db->fetchOne('SELECT b.id, b.country, n.name, l.lower, l.upper FROM bandNames n, bands b, bandLimits l WHERE b.bandLimit=l.id AND b.bandName=n.id AND b.id = ? LIMIT 1', $id);

	$newObj = $self->clone(
		id      => $bandInfo->{id},
		country => $bandInfo->{country},
		db      => $self->db,
		name    => $bandInfo->{name},
		lower   => $bandInfo->{lower},
		upper   => $bandInfo->{upper},
	) if ($bandInfo);

	return $newObj;
}

=item C<clone>

This method creates a copy of the existing object, with some values overridden
by any optional given 'extra' parameters, supplied as a list of key/values.
C<clone> does not fail, unless you specify attributes which are not known
to the object (handled by the Moose framework).

A reference to the new object is returned.

TODO: Unit test

=cut

sub clone {
	my ($self, %extra) = @_; # extra being specific overrides
	my %params; # Build up an argument list to new()

	# First copy the known attributes across
	foreach my $attrib (qw/id lower upper name country/) {
		$params{$attrib} = $self->$attrib();
	}

	# Now override some parameters with caller-specified arguments
	foreach my $param (keys(%extra)) {
		$params{$param} = $extra{$param};
	}

	$self->logger->trace('%s::clone(%s)', $self, \%params);
	return ref($self)->new(%params);
}

=back

=cut

1;
