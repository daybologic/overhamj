--
-- OverHam; An object-orientated ham radio math and tool library
-- Copyright (c) 2015-2017, Duncan Ross Palmer (2E0EOL),
-- All rights reserved.
--
-- Redistribution and use in source and binary forms, with or without
-- modification, are permitted provided that the following conditions are met:
--
--     * Redistributions of source code must retain the above copyright notice,
--       this list of conditions and the following disclaimer.
--
--     * Redistributions in binary form must reproduce the above copyright
--       notice, this list of conditions and the following disclaimer in the
--       documentation and/or other materials provided with the distribution.
--
--     * Neither the name of the Daybo Logic nor the names of its contributors
--       may be used to endorse or promote products derived from this software
--       without specific prior written permission.
--
-- THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
-- AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
-- IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
-- ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE
-- LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
-- CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
-- SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
-- INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
-- CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
-- ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
-- POSSIBILITY OF SUCH DAMAGE.
--

CREATE TABLE qcodes (code CHAR(2) PRIMARY KEY, class INT NOT NULL default 0, meaningTx VARCHAR(255) NOT NULL default '', meaningRx VARCHAR(255) NOT NULL default '');

INSERT INTO qcodes VALUES('LE', 0, 'What is your expected signal?', 'The expected signal is low');
INSERT INTO qcodes VALUES('RA', 0, 'What is the name (or callsign) of your station?', 'The name (or callsign) of my station is');
INSERT INTO qcodes VALUES('RW', 0, 'Shall I inform ... that you are calling him on ... kHz (or MHz)?', 'Please inform ... that I am calling him on ... kHz (or MHz).');
INSERT INTO qcodes VALUES('RQ', 0, 'Shall I send faster?', 'Send faster (... wpm)');
INSERT INTO qcodes VALUES('UC', 0, 'What is the number (or other indication) of the last message you received from me (or from ... (call sign))?', 'The number (or other indication) of the last message I received from you (or from ... (call sign)) is ...');
INSERT INTO qcodes VALUES('TH', 0, 'What is your position in latitude and longitude (or according to any other indication)?', 'My position is ... latitude...longitude');
INSERT INTO qcodes VALUES('RN', 0, 'Are you troubled by (natural) static?', 'I am troubled by (natural) static.');
INSERT INTO qcodes VALUES('RG', 0, 'Will you tell me my exact frequency (or that of ...)?', 'Your exact frequency (or that of ... ) is ... kHz (or MHz).');
INSERT INTO qcodes VALUES('UD', 0, 'Have you received the urgency signal sent by ... (call sign of mobile station)?', 'I have received the urgency signal sent by ... (call sign of mobile station) at ... hours.');
INSERT INTO qcodes VALUES('RZ', 0, 'Who is calling me?', 'You are being called by ... on ... kHz (or MHz)');
INSERT INTO qcodes VALUES('TR', 0, 'What is the correct time?', 'The correct time is ... hours');
INSERT INTO qcodes VALUES('TX', 0, 'Will you keep your station open for further communication with me until further notice (or until ... hours)?', 'I will keep my station open for further communication with you until further notice (or until ... hours).');
INSERT INTO qcodes VALUES('SZ', 0, 'Shall I send each word or group more than once?', 'Send each word or group twice (or ... times).');
INSERT INTO qcodes VALUES('ST', 0, '', '–	Here is a broadcast message to all amateurs.');
INSERT INTO qcodes VALUES('SR', 0, 'Do you want me to repeat my call?', 'Please repeat your call; I did not hear you.');
INSERT INTO qcodes VALUES('RV', 0, 'Are you ready?', 'I am ready.');
INSERT INTO qcodes VALUES('SP', 0, 'Will you relay a message to ...?', 'I will relay a message to ... .');
INSERT INTO qcodes VALUES('TA', 0, 'Shall I cancel telegram (message) No. ... as if it had not been sent?', 'Cancel telegram (message) No. ... as if it had not been sent.');
INSERT INTO qcodes VALUES('RU', 0, 'Have you anything for me?', 'I have nothing for you.');
INSERT INTO qcodes VALUES('RH', 0, 'Does my frequency vary?', 'Your frequency varies.');
INSERT INTO qcodes VALUES('UE', 0, 'Can you speak in ... (language), – with interpreter if necessary; if so, on what frequencies?', 'I can speak in ... (language) on ... kHz (or MHz).');
INSERT INTO qcodes VALUES('SK', 0, 'Can you hear me between your signals?', 'I can hear you between my signals.');
INSERT INTO qcodes VALUES('TU', 0, 'At what times are you operating?', 'I am operating from ... to ... hours.');
INSERT INTO qcodes VALUES('RS', 0, 'Shall I send more slowly?', 'Send more slowly (... wpm)');
INSERT INTO qcodes VALUES('RK', 0, 'What is the readability of my signals (or those of ...)?', 'The readability of your signals (or those of ...) is ... (1 to 5).');
INSERT INTO qcodes VALUES('SG', 0, 'Shall I send ... telegrams (messages) at a time?', 'Send ... telegrams (messages) at a time.');
INSERT INTO qcodes VALUES('RT', 0, 'Shall I cease or suspend operation?/ shutoff the radio', 'I am suspending operation. /shutting off the radio');
INSERT INTO qcodes VALUES('SL', 0, 'Can you acknowledge receipt?', 'I am acknowledging receipt.');
INSERT INTO qcodes VALUES('SB', 0, 'Are my signals fading?', 'Your signals are fading.');
INSERT INTO qcodes VALUES('TC', 0, 'How many telegrams (messages) have you to send?', 'I have ... telegrams (messages) for you (or for ...).');
INSERT INTO qcodes VALUES('RM', 0, 'Do you have (man-made) interference?', 'I have (man-made) interference.');
INSERT INTO qcodes VALUES('RL', 0, 'Are you busy?', 'I am busy. (or I am busy with ... ) Please do not interfere.');
INSERT INTO qcodes VALUES('SY', 0, 'Shall I change to transmission on another frequency?', 'Change to transmission on another frequency (or on ... kHz (or MHz)).');
INSERT INTO qcodes VALUES('SM', 0, 'Shall I repeat the last telegram (message) which I sent you, or some previous telegram (message)?', 'Repeat the last telegram (message) which you sent me (or telegram(s) (message(s)) numbers(s) ...).');
INSERT INTO qcodes VALUES('RJ', 0, 'How many voice contacts do you want to make?', 'I want to make ... voice contacts.');
INSERT INTO qcodes VALUES('RO', 0, 'Shall I increase power?', 'Increase power.');
INSERT INTO qcodes VALUES('SN', 0, 'Did you hear me (or ... (call sign)) on .. kHz (or MHz)?', 'I did hear you (or ... (call sign)) on ... kHz (or MHz).');
INSERT INTO qcodes VALUES('SU', 0, 'Shall I send or reply on this frequency (or on ... kHz (or MHz))?', 'Send or reply on this frequency (or on ... kHz (or MHz)).');
INSERT INTO qcodes VALUES('RI', 0, 'How is the tone of my transmission?', 'The tone of your transmission is (1. Good; 2. Variable; 3. Bad)');
INSERT INTO qcodes VALUES('SA', 0, 'What is the strength of my signals (or those of ... )?', 'The strength of your signals (or those of ...) is ... (1 to 5).');
INSERT INTO qcodes VALUES('RP', 0, 'Shall I decrease power?', 'Decrease power.');
INSERT INTO qcodes VALUES('SO', 0, 'Can you communicate with ... direct or by relay?', 'I can communicate with ... direct (or by relay through ...).');
INSERT INTO qcodes VALUES('SX', 0, 'Will you listen to ... (call sign(s) on ... kHz (or MHz))?', 'I am listening to ... (call sign(s) on ... kHz (or MHz))');
INSERT INTO qcodes VALUES('SD', 0, 'Is my keying defective?', 'Your keying is defective.');
INSERT INTO qcodes VALUES('UF', 0, 'Have you received the distress signal sent by ... (call sign of mobile station)?', 'I have received the distress signal sent by ... (call sign of mobile station) at ... hours.');
INSERT INTO qcodes VALUES('RX', 0, 'Shall I standby / When will you call me again?', 'Please standby / I will call you again at ... (hours) on ... kHz (or MHz)');
INSERT INTO qcodes VALUES('SW', 0, 'Will you send on this frequency (or on ... kHz (or MHz))?', 'I am going to send on this frequency (or on ... kHz (or MHz)).');
INSERT INTO qcodes VALUES('SS', 0, 'What working frequency will you use?', 'I will use the working frequency ... kHz (or MHz).');
INSERT INTO qcodes VALUES('UA', 0, 'Have you news of ... (call sign)?', 'Here is news of ... (call sign).');
INSERT INTO qcodes VALUES('RB', 0, 'What is your distance?', 'My distance is ____.');
INSERT INTO qcodes VALUES('RC', 0, 'What is your true bearing?', 'My true bearing is ____ degrees.');
INSERT INTO qcodes VALUES('RD', 0, 'Where are you bound for?', 'I am bound for ____.');
INSERT INTO qcodes VALUES('RF', 0, 'Where are you bound from?', 'I am bound from ____.');
INSERT INTO qcodes VALUES('AB', 0, 'May I have clearance (for ...) from ... (place) to ... (place) at flight level/altitude ... ?', 'You are cleared (or ... is cleared) by ... from ... (place) to ... (place) at flight level/altitude ...');
INSERT INTO qcodes VALUES('AF', 0, 'Will you advise me when you are (were) at (over) ... (place)?', 'I am (was) at (over) ... (place) (at ... hours) at flight level/altitude ...');
INSERT INTO qcodes VALUES('AH', 0, 'What is your height above ... (datum)?', 'I am at .... flight level/altitude ...');
INSERT INTO qcodes VALUES('AI', 0, 'What is the essential traffic respecting my aircraft?', 'The essential traffic respecting your aircraft is ...');
INSERT INTO qcodes VALUES('AK', 0, 'Is there any risk of collision?', 'There is risk of collision.');
INSERT INTO qcodes VALUES('AM', 0, 'What is the latest available meteorological observation for ... (place)?', 'Meteorological observation made at ... (place) at ... hours was as follows ...');
INSERT INTO qcodes VALUES('AN', 0, 'What is the surface wind direction and speed at ... (place)?', 'The surface wind direction and speed at ... (place) at ... hours is ... (direction) ... (speed).');
INSERT INTO qcodes VALUES('AO', 0, 'What is the wind direction in degrees TRUE and speed at ... (position or zone/s) at each of the ... (figures) ... (units) levels above ... (datum)?', 'The wind direction and speed at (position or zone/s) at flight level/altitude ... is:');
INSERT INTO qcodes VALUES('AP', 0, 'Shall I listen for you (or for ...) on ... kHz (... MHz)?', 'Listen for me (or for ...) on ... kHz (... MHz).');
INSERT INTO qcodes VALUES('AR', 0, 'May I stop listening on the watch frequency for ... minutes?', 'You may stop listening on the watch frequency for ... minutes.');
INSERT INTO qcodes VALUES('AU', 0, 'Where may I jettison fuel?', 'I am about to jettison fuel.');
INSERT INTO qcodes VALUES('AY', 0, 'Will you advise me when you pass (passed) ... (place) bearing 090 (270) degrees relative to your heading?', 'I passed ... (place) bearing ... degrees relative to my heading at ... hours.');
INSERT INTO qcodes VALUES('AZ', 0, 'Are you experiencing communication difficulties through flying in a storm?', 'I am experiencing communication difficulties through flying in a storm.');
INSERT INTO qcodes VALUES('BA', 0, 'What is the horizontal visibility at ... (place)?', 'The horizontal visibility at ... (place) at ... hours is ... (distance figures and units).');
INSERT INTO qcodes VALUES('BB', 0, 'What is the amount, type and height above official aerodrome elevation of the base of the cloud [at ... (place)]?', 'The amount, type and height above official aerodrome elevation of the base of the cloud at ... (place) at ... hours is:');
INSERT INTO qcodes VALUES('BC', 0, 'Report meteorological conditions as observed from your aircraft [at ... (position or zone)] [(at ... hours)].', 'The meteorological conditions as observed from my aircraft at ... (position or zone) at ... hours at ... (figures and units) height above ... (datum) are ...');
INSERT INTO qcodes VALUES('BD', 0, 'How much fuel have you remaining (expressed as hours and/or minutes of consumption)?', 'My fuel endurance is ... (hours and/or minutes).');
INSERT INTO qcodes VALUES('BF', 0, 'Are you flying in cloud?', 'I am flying in cloud at ... flight level/altitude ... [and I am ascending (descending) to flight level/altitude ...].');
INSERT INTO qcodes VALUES('BG', 0, 'Are you flying above cloud?', 'I am flying above cloud and at flight level/altitude ...');
INSERT INTO qcodes VALUES('BH', 0, 'Are you flying below cloud?', 'I am flying below cloud and at flight level/altitude ...');
INSERT INTO qcodes VALUES('BI', 0, 'Is flight under IFR compulsory at ... (place) [or from ... to ... (place)]?', 'Flight under IFR is compulsory at ... (place) [or from ... to ... (place)].');
INSERT INTO qcodes VALUES('BJ', 0, 'What is the amount, type and height above ... (datum) of the top of the cloud [at ... (position or zone)]?', 'At ... hours at ... (position or zone) the top of the cloud is:');
INSERT INTO qcodes VALUES('BK', 0, 'Are you flying with no cloud in your vicinity?', 'I am flying with no cloud in my vicinity and at flight level/altitude ...');
INSERT INTO qcodes VALUES('BM', 0, 'Has ... sent any messages for me?', 'Here is the message sent by ... at ... hours.');
INSERT INTO qcodes VALUES('BN', 0, 'Are you flying between two layers of cloud?', 'I am flying between two layers of cloud and at flight level/altitude ...');
INSERT INTO qcodes VALUES('BO', 0, 'What is the nearest aerodrome at which flight under VFR is permissible and which would be suitable for my landing?', 'Flying under VFR is permissible at ... (place) which would be suitable for your landing.');
INSERT INTO qcodes VALUES('BP', 0, 'Are you flying in and out of cloud?', 'I am flying in and out of cloud and at flight level/altitude ...');
INSERT INTO qcodes VALUES('BT', 0, 'What is the runway visual range at ... (place)?', 'The runway visual range at ... (place) at ... hours is ... (distance figures and units).');
INSERT INTO qcodes VALUES('BV', 0, 'Have you reached flight level/altitude ... [or ... (area or place)]?', 'I have reached ... flight level/altitude ... [or ... (area or place)].');
INSERT INTO qcodes VALUES('BX', 0, 'Have you left ... flight level/altitude ... [or ... (area or place)]?', 'I have left ... flight level/altitude ... [or ... (area or place)].');
INSERT INTO qcodes VALUES('BZ', 0, 'Report your flying conditions in relation to clouds.', 'The reply to QBZ ? is given by the appropriate answer form of signals QBF, QBG, QBH, QBK, QBN and QBP.');
INSERT INTO qcodes VALUES('CA', 0, 'May I change my flight level/altitude from ... to ... ?', 'You may change your flight level/altitude from ... to ...');
INSERT INTO qcodes VALUES('CE', 0, 'When may I expect approach clearance?', 'Expect approach clearance at ... hours.');
INSERT INTO qcodes VALUES('CH', 0, 'May I taxi to ... (place)?', 'Cleared to taxi to ... (place).');
INSERT INTO qcodes VALUES('CX', 0, 'What is your full call sign?', 'My full call sign is ...');
INSERT INTO qcodes VALUES('DB', 0, 'Have you sent message ... to ... ?', 'I have sent message ... to ...');
INSERT INTO qcodes VALUES('DL', 0, 'Do you intend to ask me for a series of bearings?', 'I intend to ask you for a series of bearings.');
INSERT INTO qcodes VALUES('DM', 0, 'Will you indicate the MAGNETIC heading for me to steer towards you (or ...) with no wind?', 'The MAGNETIC heading for you to steer to reach me (or ...) with no wind was ... degrees (at ... hours).');
INSERT INTO qcodes VALUES('DP', 0, 'Will you accept control (or responsibility) of (for) ... now (or at ... hours)?', 'I will accept control (or responsibility) of (for) ... now (or at ... hours).');
INSERT INTO qcodes VALUES('DR', 0, 'What is my MAGNETIC bearing from you (or from ...)?', 'Your MAGNETIC bearing from me (or from ...) was ... degrees (at ... hours).');
INSERT INTO qcodes VALUES('DT', 0, 'Are you flying in visual meteorological condition?', 'I am flying in visual meteorological condition.');
INSERT INTO qcodes VALUES('DV', 0, 'Are you flying in a flight visibility of less than ... (figures and units)?', 'I am flying in a flight visibility of less than ... (figures and units) at flight level/altitude ...');
INSERT INTO qcodes VALUES('EA', 0, 'May I cross the runway ahead of me?', 'You may cross the runway ahead of you.');
INSERT INTO qcodes VALUES('EB', 0, 'May I turn at the intersection?', 'Taxi as follows at the intersection ...');
INSERT INTO qcodes VALUES('EC', 0, 'May I make a 180-degree turn and return down the runway?', 'You may make a 180-degree turn and return down the runway.');
INSERT INTO qcodes VALUES('ED', 0, 'Shall I follow the pilot vehicle?', 'Follow the pilot vehicle.');
INSERT INTO qcodes VALUES('EK', 0, 'Are you ready for immediate take-off?', 'I am ready for immediate take-off.');
INSERT INTO qcodes VALUES('EL', 0, 'May I take-off (and make a ... hand turn after take-off)?', 'You are cleared to take-off (turn as follows after take-off ...).');
INSERT INTO qcodes VALUES('EM', 0, 'What is the condition of the landing surface at ... (place)?', 'The condition of the landing surface at ... (place) is ...');
INSERT INTO qcodes VALUES('EN', 0, 'Shall I hold my position?', 'Hold your position');
INSERT INTO qcodes VALUES('ES', 0, 'Is a right-hand circuit in force at ... (place)?', 'A right-hand circuit is in force at ... (place).');
INSERT INTO qcodes VALUES('FA', 0, 'What is the meteorological forecast for ... (flight, route, section of route or zone) for the period ... hours until ... hours?', 'The meteorological forecast for ... (flight, route, section of route or zone) for the period ... hours until ... hours is ...');
INSERT INTO qcodes VALUES('FC', 0, 'What is the amount, the type and the height above ... (datum) of the base of the cloud at ... (place, position or zone)?', 'At ... (place, position or zone) the base of the cloud is ... eighths ... type at ... (figures and units) height above ... (datum).');
INSERT INTO qcodes VALUES('FE', 0, 'What should I set on the subscale of my altimeter so that the instrument would indicate its height above the reference elevation being used?', 'If you set the subscale of your altimeter to read ... millibars, the instrument would indicate its height above aerodrome elevation (above threshold, runway number ...).');
INSERT INTO qcodes VALUES('FF', 0, '[At ... (place)] what is the present atmospheric pressure converted to mean sea level in accordance with meteorological practice?', 'At ... (place) the atmospheric pressure converted to mean sea level in accordance with meteorological practice is (or was determined at ... hours to be) ... millibars.');
INSERT INTO qcodes VALUES('FG', 0, 'Am I overhead?', 'You are overhead.');
INSERT INTO qcodes VALUES('FH', 0, 'May I descend below the clouds?', 'You may descend below the clouds.');
INSERT INTO qcodes VALUES('FI', 0, 'Are the aerodrome lights lit?', 'The aerodrome lights are lit.');
INSERT INTO qcodes VALUES('FL', 0, 'Will you send up pyrotechnical lights?', 'I will send up pyrotechnical lights.');
INSERT INTO qcodes VALUES('FO', 0, 'May I land immediately?', 'You may land immediately.');
INSERT INTO qcodes VALUES('FP', 0, 'Will you give me the latest information concerning ... facility [at ... (place)]?', 'The latest information concerning ... facility [at ... (place)] is as follows ...');
INSERT INTO qcodes VALUES('FQ', 0, 'Are the approach and runway lights lit?', 'The approach and runway lights are lit.');
INSERT INTO qcodes VALUES('FR', 0, 'Does my landing gear appear damaged?', 'Your landing gear appears damaged.');
INSERT INTO qcodes VALUES('FS', 0, 'Is the radio facility at ... (place) in operation?', 'The radio facility at ... (place) is in operation (or will be in operation in ... hours).');
INSERT INTO qcodes VALUES('FT', 0, 'Between what heights above ... (datum) has ice formation been observed [at ... (position or zone)]?', 'Ice formation has been observed at ... (position or zone) in the type of ... and with an accretion rate of ... between ... (figures and units) and ... (figures and units) heights above ... (datum).');
INSERT INTO qcodes VALUES('FU', 0, 'What is the magnetic direction (or number) of the runway to be used?', 'The magnetic direction (or number) of the runway to be used is ...');
INSERT INTO qcodes VALUES('FV', 0, 'Are the floodlights switched on?', 'The floodlights are switched on.');
INSERT INTO qcodes VALUES('FW', 0, 'What is the length of the runway in use in ... (units)?', 'The length of runway ... now in use is ... (figures and units).');
INSERT INTO qcodes VALUES('FY', 0, 'Please report the present meteorological landing conditions [at ... (place)].', 'The present meteorological landing conditions at ... (place) are ...');
INSERT INTO qcodes VALUES('FZ', 0, 'What is the aerodrome meteorological forecast for ... (place) for the period ... hours until ... hours?', 'The aerodrome meteorological forecast for ... (place) for the period ... hours until ... hours is ...');
INSERT INTO qcodes VALUES('GD', 0, 'Are there on my track any obstructions whose elevation equals or exceeds my altitude?', 'There are obstructions on your track ... (figures and units) height above ... (datum).');
INSERT INTO qcodes VALUES('GE', 0, 'What is my distance to your station (or to ...)?', 'Your distance to my station (or to ...) is ... (distance figures and units).');
INSERT INTO qcodes VALUES('GH', 0, 'May I land using ... (procedure or facility)?', 'You may land using ... (procedure or facility).');
INSERT INTO qcodes VALUES('GL', 0, 'May I enter the ... (control area or zone) at ... (place)?', 'You may enter the ... (control area or zone) at ... (place).');
INSERT INTO qcodes VALUES('GN', 0, 'May I be cleared to land [at ... (place)]?', 'You are cleared to land [at ... (place)].');
INSERT INTO qcodes VALUES('GP', 0, 'What is my number for landing?', 'You are number ... to land.');
INSERT INTO qcodes VALUES('GQ', 0, 'May I hold at ... (place)?', 'Hold at ... (place) at flight level/altitude ... (datum) and await further clearance.');
INSERT INTO qcodes VALUES('GW', 0, 'Does my landing gear appear to be down and in place?', 'Your landing gear appears to be down and in place.');
INSERT INTO qcodes VALUES('HE', 0, 'Will you inform me when you are on ... leg of approach?', 'I am on ...');
INSERT INTO qcodes VALUES('HG', 0, 'May I enter traffic circuit at flight level/altitude ...?', 'Cleared to enter traffic circuit at flight level/altitude ...');
INSERT INTO qcodes VALUES('HH', 0, 'Are you making an emergency landing?', 'I am making an emergency landing.');
INSERT INTO qcodes VALUES('HZ', 0, 'Shall I circle the aerodrome (or go around)?', 'Circle the aerodrome (or go around).');
INSERT INTO qcodes VALUES('IC', 0, 'May I establish communication with ... radio station on ... kHz (or ... MHz.) now (or at ... hours)?', 'Establish communication with ... radio station on ... kHz. (or MHz.) now (or at ...hours).');
INSERT INTO qcodes VALUES('IF', 0, 'What frequency is ... using?', '... is using ... kHz (or ... MHz.).');
INSERT INTO qcodes VALUES('JG', 0, 'Shall I revert to automatic relay?', 'Revert to automatic relay.');
INSERT INTO qcodes VALUES('KF', 0, 'May I be relieved (at ... hours)?', 'You may expect to be relieved at ... hours [by ...');
INSERT INTO qcodes VALUES('KO', 0, 'What other units are (or will be) taking part in the operation [... (identification of operation)]?', 'In the operation [... (identification)], the following units are (or will be) taking part ... (name of units).');
INSERT INTO qcodes VALUES('KP', 0, 'Which pattern of search is being followed?', 'The search pattern is ...');
INSERT INTO qcodes VALUES('LB', 0, 'Will you monitor ... station and report regarding range, quality, etc.?', 'I have monitored ... station and report (briefly) as follows ...');
INSERT INTO qcodes VALUES('LH', 0, 'Will you use simultaneous keying on ... frequency and ... frequency?', 'I will now key simultaneously on ... frequency and ... frequency.');
INSERT INTO qcodes VALUES('LV', 0, 'Is the ... radio facility still required?', 'The ... radio facility is still required.');
INSERT INTO qcodes VALUES('MI', 0, 'Report the vertical distribution of cloud [at ... (position or zone)] as observed from your aircraft.', 'The vertical distribution of cloud as observed from my aircraft at ... hours at ... (position or zone) is :');
INSERT INTO qcodes VALUES('MU', 0, 'What is the surface temperature at ... (place) and what is the dew point temperature at that place?', 'The surface temperature at ... (place) at ... hours is ... degrees and the dew point temperature at that time and place is ... degrees.');
INSERT INTO qcodes VALUES('MW', 0, 'At ... (position or zone) what is (are) the flight level(s)/altitude(s) ... of the zero Celsius isotherm(s)?', 'At ... (position or zone) the zero Celsius isotherm(s) is (are) at flight level(s)/altitude(s) ...');
INSERT INTO qcodes VALUES('MX', 0, 'What is the air temperature [at ... (position or zone)] (at ... hours) at flight level/altitude ...?', 'At ... (position or zone) at ... hours the air temperature is ... (degrees and units) at flight level/altitude ...');
INSERT INTO qcodes VALUES('MZ', 0, 'Have you any amendments to the flight forecast in respect of section of route yet to be traversed?', 'The following amendment(s) should be made to the flight forecast ...');
INSERT INTO qcodes VALUES('NE', 0, 'What indication will my altimeter give on landing at ... (place) at ... hours, my sub-scale being set to 1013.2 millibars (29.92 inches)?', 'On landing at ... (place) at ... hours, with your sub-scale being set to 1013.2 millibars (29.92 inches), your altimeter will indicate ... (figures and units).');
INSERT INTO qcodes VALUES('NH', 0, 'What should I set on the subscale of my altimeter so that the instrument would indicate its elevation if my aircraft were on the ground at your station?', 'If you set the subscale of your altimeter to read ... millibars, the instrument would indicate its elevation if your aircraft were on the ground at my station at ... hours.');
INSERT INTO qcodes VALUES('NI', 0, 'Between what heights above ... (datum) has turbulence been observed at ... (position or zone)?', 'Turblence has been observed at ... (position or zone) with an intensity of ... between ... (figures and units) and ... (figures and units) heights above ... (datum).');
INSERT INTO qcodes VALUES('NT', 0, 'What is the maximum speed of the surface wind at ... (place)?', 'The maximum speed of the surface wind at ... (place) at ... hours is ... (speed figures and units).');
INSERT INTO qcodes VALUES('NY', 0, 'What is the present weather and the intensity thereof at ... (place, position or zone)?', 'The present weather and intensity thereof at ... (place, position or zone) at ... hours is ...');
INSERT INTO qcodes VALUES('OA', 0, 'Can you communicate by radiotelegraphy (500 kHz)?', 'I can communicate by radiotelegraphy (500 kHz).');
INSERT INTO qcodes VALUES('OB', 0, 'Can you communicate by radiotelephony (2182 kHz)?', 'I can communicate by radiotelephony (2182 kHz).');
INSERT INTO qcodes VALUES('OC', 0, 'Can you communicate by radiotelephony (channel 16 - frequency 156.80 MHz)?', 'I can communicate by radiotelephony (channel 16 - frequency 156.80 MHz).');
INSERT INTO qcodes VALUES('OE', 0, 'Have you received the safety signal sent by ... (name and/or call sign)?', 'I have received the safety signal sent by ... (name and/or call sign).');
INSERT INTO qcodes VALUES('OF', 0, 'What is the commercial quality of my signals?', 'The quality of your signals is ...');
INSERT INTO qcodes VALUES('OG', 0, 'How many tapes have you to send?', 'I have ... tapes to send.');
INSERT INTO qcodes VALUES('OH', 0, 'Shall I send a phasing signal for ... seconds?', 'Send a phasing signal for ... seconds.');
INSERT INTO qcodes VALUES('OI', 0, 'Shall I send my tape?', 'Send your tape.');
INSERT INTO qcodes VALUES('OJ', 0, 'Will you listen on ... kHz (or MHz) for signals of emergency position-indicating radiobeacons?', 'I am listening on ... kHz (or MHz) for signals of emergency position-indicating radiobeacons.');
INSERT INTO qcodes VALUES('OK', 0, 'Have you received the signals of an emergency position-indicating radiobeacon on ... kHz (or MHz)?', 'I have received the signals of an emergency position-indicating radiobeacon on ... kHz (or MHz).');
INSERT INTO qcodes VALUES('OL', 0, 'Is your vessel fitted for reception of selective calls? If so, what is your selective call number or signal?', 'My vessel is fitted for the reception of selective calls. My selective call number or signal is ...');
INSERT INTO qcodes VALUES('OM', 0, 'On what frequencies can your vessel be reached by a selective call?', 'My vessel can be reached by a selective call on the following frequency/ies ... (periods of time to be added if necessary).');
INSERT INTO qcodes VALUES('OO', 0, 'Can you send on any working frequency?', 'I can send on any working frequency.');
INSERT INTO qcodes VALUES('OT', 0, 'Do you hear my call; what is the approximate delay in minutes before we may exchange traffic?', 'I hear your call; the approximate delay is ... minutes.');
INSERT INTO qcodes VALUES('RE', 0, 'What is your estimated time of arrival at ... (or over ...) (place)?', 'My estimated time of arrival at ... (or over ...) (place) is ... hours.');
INSERT INTO qcodes VALUES('RR', 0, 'Are you ready for automatic operation?', 'I am ready for automatic operation. Send at ... words per minute.');
INSERT INTO qcodes VALUES('SH', 0, 'Are you able to home on your direction-finding equipment?', 'I am able to home on my D/F equipment (on station ...).');
INSERT INTO qcodes VALUES('SJ', 0, 'What is the charge to be collected to ... including your internal charge?', 'The charge to be collected to ... including my internal charge is ... francs.');
INSERT INTO qcodes VALUES('SQ', 0, 'Have you a doctor on board (or is ... (name of person) on board)?', 'I have a doctor on board (or ... (name of person) is on board).');
INSERT INTO qcodes VALUES('SV', 0, 'Shall I send a series of Vs on this frequency (or on ... kHz (or MHz))?', 'Send a series of Vs on this frequency (or on ... kHz (or MHz)).');
INSERT INTO qcodes VALUES('TB', 0, 'Do you agree with my counting of words?', 'I do not agree with your counting of words; I will repeat the first letter or digit of each word or group.');
INSERT INTO qcodes VALUES('TF', 0, 'Will you give me the position of my station according to the bearings taken by the direction-finding stations which you control?', 'The position of your station according to the bearings taken by the D/F stations which I control was ... latitude, ... longitude (or other indication of position), class ... at ... hours.');
INSERT INTO qcodes VALUES('TI', 0, 'What is your TRUE track? [AP13]', 'My TRUE track is ... degrees. [AP13]');
INSERT INTO qcodes VALUES('TN', 0, 'At what time did you depart from ... (place)?', 'I departed from ... (place) at ... hours.');
INSERT INTO qcodes VALUES('TQ', 0, 'Can you communicate with my station by means of the International Code of Signals (INTERCO)?', 'I am going to communicate with your station by means of the International Code of Signals (INTERCO).');
INSERT INTO qcodes VALUES('TV', 0, 'Shall I stand guard for you on the frequency of ... kHz (or MHz) (from ... to ... hours)?', 'Stand guard for me on the frequency of ... kHz (or MHz) (from ... to ... hours).');
INSERT INTO qcodes VALUES('UG', 0, 'Will you be forced to alight (or land)? [AP13]', 'I am forced to alight (or land) immediately.');
INSERT INTO qcodes VALUES('UI', 0, 'Are your navigation lights working? [AP13]', 'My navigation lights are working. [AP13]');
INSERT INTO qcodes VALUES('UJ', 0, 'Will you indicate the TRUE track to reach you (or ...)? [AP13]', 'The TRUE track to reach me (or ...) is ... degrees at ... hours. [AP13]');
INSERT INTO qcodes VALUES('UK', 0, 'Can you tell me the condition of the sea observed at ... (place or coordinates)? [AP13]', 'The sea at ... (place or coordinates) is ... [AP13]');
INSERT INTO qcodes VALUES('UL', 0, 'Can you tell me the swell observed at ... (place or coordinates)? [AP13]', 'The swell at ... (place or coordinates) is ... [AP13]');
INSERT INTO qcodes VALUES('UM', 0, 'May I resume normal working?', 'Normal working may be resumed.');
INSERT INTO qcodes VALUES('UQ', 0, 'Shall I train my searchlight nearly vertical on a cloud, occulting if possible and, if your aircraft is seen, deflect the beam up wind and on the water (or land) to facilitate your landing?', 'Please train your searchlight on a cloud, occulting if possible and, if my aircraft is seen or heard, deflect the beam up wind and on the water (or land) to facilitate my landing. [AP13]');
INSERT INTO qcodes VALUES('UX', 0, 'Do you have any navigational warnings or gale warnings in force? [AP14]', 'I have the following navigational warning(s) or gale warning(s) in force: ... [AP14]');
INSERT INTO qcodes VALUES('UZ', 0, 'May I resume restricted working? [AP14]', 'Distress phase still in force; restricted working may be resumed. [AP14]');

CREATE TABLE countries (code CHAR(2) NOT NULL PRIMARY KEY, name VARCHAR(30) NOT NULL);
INSERT INTO countries VALUES('GB', 'United Kingdom');

CREATE TABLE bandNames (id INTEGER NOT NULL, name VARCHAR(10));
INSERT INTO bandNames VALUES(213001, 'Amateur LF');
INSERT INTO bandNames VALUES(213002, '160m amateur top band, MF');
INSERT INTO bandNames VALUES(213003, '80m amateur');
INSERT INTO bandNames VALUES(213004, '40m amateur');
INSERT INTO bandNames VALUES(213005, '30m amateur');
INSERT INTO bandNames VALUES(213006, '20m amateur');
INSERT INTO bandNames VALUES(213007, '17m amateur');
INSERT INTO bandNames VALUES(213008, '15m amateur');
INSERT INTO bandNames VALUES(213009, '12m amateur');
INSERT INTO bandNames VALUES(213010, '10m amateur');
INSERT INTO bandNames VALUES(213011, '6m amateur');
INSERT INTO bandNames VALUES(213012, '4m amateur');
INSERT INTO bandNames VALUES(213013, '2m amateur');
INSERT INTO bandNames VALUES(213014, '70cm amateur');
INSERT INTO bandNames VALUES(213015, '23cm amateur');
INSERT INTO bandNames VALUES(213016, '10GHz amateur A');
INSERT INTO bandNames VALUES(213017, '10GHz amateur B');

CREATE TABLE bandLimits (id INTEGER NOT NULL, lower, upper);
INSERT INTO bandLimits VALUES(633001,      135700,      137800);
INSERT INTO bandLimits VALUES(633002,     1810000,     2000000);
INSERT INTO bandLimits VALUES(633003,     3500000,     3800000);
INSERT INTO bandLimits VALUES(633004,     7000000,     7100000);
INSERT INTO bandLimits VALUES(633005,    10100000,    10150000);
INSERT INTO bandLimits VALUES(633006,    14000000,    14350000);
INSERT INTO bandLimits VALUES(633007,    18068000,    18168000);
INSERT INTO bandLimits VALUES(633008,    21000000,    21450000);
INSERT INTO bandLimits VALUES(633009,    24890000,    24990000);
INSERT INTO bandLimits VALUES(633010,    28000000,    29700000);
INSERT INTO bandLimits VALUES(633011,    50000000,    52000000);
INSERT INTO bandLimits VALUES(633012,    70000000,    70500000);
INSERT INTO bandLimits VALUES(633013,   144000000,   146000000);
INSERT INTO bandLimits VALUES(633014,   430000000,   440000000);
INSERT INTO bandLimits VALUES(633015,  1240000000,  1325000000);
INSERT INTO bandLimits VALUES(633016, 10000000000, 10125000000);
INSERT INTO bandLimits VALUES(633017, 10225000000, 10500000000);

CREATE TABLE bands (id INTEGER NOT NULL PRIMARY KEY, bandName INTEGER NOT NULL, bandLimit INTEGER NOT NULL, country CHAR(2) NOT NULL);
INSERT INTO bands VALUES(433001, 213001, 633001, 'GB');
INSERT INTO bands VALUES(433002, 213002, 633002, 'GB');
INSERT INTO bands VALUES(433003, 213003, 633003, 'GB');
INSERT INTO bands VALUES(433004, 213004, 633004, 'GB');
INSERT INTO bands VALUES(433005, 213005, 633005, 'GB');
INSERT INTO bands VALUES(433006, 213006, 633006, 'GB');
INSERT INTO bands VALUES(433007, 213007, 633007, 'GB');
INSERT INTO bands VALUES(433008, 213008, 633008, 'GB');
INSERT INTO bands VALUES(433009, 213009, 633009, 'GB');
INSERT INTO bands VALUES(433010, 213010, 633010, 'GB');
INSERT INTO bands VALUES(433011, 213011, 633011, 'GB');
INSERT INTO bands VALUES(433012, 213012, 633012, 'GB');
INSERT INTO bands VALUES(433013, 213013, 633013, 'GB');
INSERT INTO bands VALUES(433014, 213014, 633014, 'GB');
INSERT INTO bands VALUES(433015, 213015, 633015, 'GB');
INSERT INTO bands VALUES(433016, 213016, 633016, 'GB');
INSERT INTO bands VALUES(433017, 213017, 633017, 'GB');
