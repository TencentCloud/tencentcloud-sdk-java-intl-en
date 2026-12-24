/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class WhereFilter extends AbstractModel {

    /**
    * Filtered Items
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Filtered Value
    */
    @SerializedName("Values")
    @Expose
    private String [] Values;

    /**
    * Defined in the middle platform:
1: equal to; 2: greater than; 3: less than; 4: greater than or equal to; 5: less than or equal to; 6: not equal to; 9: fuzzy match; 13: non-fuzzy match; 14: bitwise AND
Enter 7 for exact match and 9 for fuzzy match. 

    */
    @SerializedName("OperatorType")
    @Expose
    private Long OperatorType;

    /**
     * Get Filtered Items 
     * @return Name Filtered Items
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Filtered Items
     * @param Name Filtered Items
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Filtered Value 
     * @return Values Filtered Value
     */
    public String [] getValues() {
        return this.Values;
    }

    /**
     * Set Filtered Value
     * @param Values Filtered Value
     */
    public void setValues(String [] Values) {
        this.Values = Values;
    }

    /**
     * Get Defined in the middle platform:
1: equal to; 2: greater than; 3: less than; 4: greater than or equal to; 5: less than or equal to; 6: not equal to; 9: fuzzy match; 13: non-fuzzy match; 14: bitwise AND
Enter 7 for exact match and 9 for fuzzy match. 
 
     * @return OperatorType Defined in the middle platform:
1: equal to; 2: greater than; 3: less than; 4: greater than or equal to; 5: less than or equal to; 6: not equal to; 9: fuzzy match; 13: non-fuzzy match; 14: bitwise AND
Enter 7 for exact match and 9 for fuzzy match. 

     */
    public Long getOperatorType() {
        return this.OperatorType;
    }

    /**
     * Set Defined in the middle platform:
1: equal to; 2: greater than; 3: less than; 4: greater than or equal to; 5: less than or equal to; 6: not equal to; 9: fuzzy match; 13: non-fuzzy match; 14: bitwise AND
Enter 7 for exact match and 9 for fuzzy match. 

     * @param OperatorType Defined in the middle platform:
1: equal to; 2: greater than; 3: less than; 4: greater than or equal to; 5: less than or equal to; 6: not equal to; 9: fuzzy match; 13: non-fuzzy match; 14: bitwise AND
Enter 7 for exact match and 9 for fuzzy match. 

     */
    public void setOperatorType(Long OperatorType) {
        this.OperatorType = OperatorType;
    }

    public WhereFilter() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WhereFilter(WhereFilter source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Values != null) {
            this.Values = new String[source.Values.length];
            for (int i = 0; i < source.Values.length; i++) {
                this.Values[i] = new String(source.Values[i]);
            }
        }
        if (source.OperatorType != null) {
            this.OperatorType = new Long(source.OperatorType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArraySimple(map, prefix + "Values.", this.Values);
        this.setParamSimple(map, prefix + "OperatorType", this.OperatorType);

    }
}

