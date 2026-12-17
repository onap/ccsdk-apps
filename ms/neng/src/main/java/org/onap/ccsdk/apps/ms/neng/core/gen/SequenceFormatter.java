/*-
 * ============LICENSE_START=======================================================
 * ONAP : CCSDK.apps
 * ================================================================================
 * Copyright (C) 2018 AT&T Intellectual Property. All rights reserved.
 * ================================================================================
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * ============LICENSE_END=========================================================
 */

package org.onap.ccsdk.apps.ms.neng.core.gen;

import org.apache.commons.lang3.StringUtils;
import org.onap.ccsdk.apps.ms.neng.core.policy.PolicySequence;

/**
 * Utility for formatting a sequence.
 */
public class SequenceFormatter {
    /**
     * Format the given sequence item/value per the given sequence policy, and return the result
     * as a string.
     */
    public static String formatSequence(long seqVal, PolicySequence seqPoly) throws Exception {
        if (seqPoly.getType() == PolicySequence.Type.ALPHA) {
            String val = Long.toString(seqVal, 36);
            return StringUtils.leftPad(val, (int) seqPoly.getLength(), '0');
        } else {
            String format = "%0" + seqPoly.getLength() + "d";
            String strVal = String.format(format, seqVal);
            return strVal;
        }
    }
}
