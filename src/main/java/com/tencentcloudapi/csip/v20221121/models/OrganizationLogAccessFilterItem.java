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

public class OrganizationLogAccessFilterItem extends AbstractModel {

    /**
    * <p>Filter field. Multiple filter conditions are in an AND relationship. Common is in an OR relationship among Uin, NickName, and MemberId.</p>
Valid values:
Common: searches Uin, NickName, and MemberId simultaneously.
Uin: root account UIN.
NickName: account nickname.
MemberId: member ID.
AppId:AppId
NodeName: department name.
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Filter value.</p>
    */
    @SerializedName("Values")
    @Expose
    private String [] Values;

    /**
    * <p>Comparison method.</p>
Valid values:
1: Equal to.
6: Not equal to.
7: In list.
8: Not in list.
9: Fuzzy match.
13: Non-fuzzy match.
    */
    @SerializedName("OperatorType")
    @Expose
    private Long OperatorType;

    /**
     * Get <p>Filter field. Multiple filter conditions are in an AND relationship. Common is in an OR relationship among Uin, NickName, and MemberId.</p>
Valid values:
Common: searches Uin, NickName, and MemberId simultaneously.
Uin: root account UIN.
NickName: account nickname.
MemberId: member ID.
AppId:AppId
NodeName: department name. 
     * @return Name <p>Filter field. Multiple filter conditions are in an AND relationship. Common is in an OR relationship among Uin, NickName, and MemberId.</p>
Valid values:
Common: searches Uin, NickName, and MemberId simultaneously.
Uin: root account UIN.
NickName: account nickname.
MemberId: member ID.
AppId:AppId
NodeName: department name.
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Filter field. Multiple filter conditions are in an AND relationship. Common is in an OR relationship among Uin, NickName, and MemberId.</p>
Valid values:
Common: searches Uin, NickName, and MemberId simultaneously.
Uin: root account UIN.
NickName: account nickname.
MemberId: member ID.
AppId:AppId
NodeName: department name.
     * @param Name <p>Filter field. Multiple filter conditions are in an AND relationship. Common is in an OR relationship among Uin, NickName, and MemberId.</p>
Valid values:
Common: searches Uin, NickName, and MemberId simultaneously.
Uin: root account UIN.
NickName: account nickname.
MemberId: member ID.
AppId:AppId
NodeName: department name.
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Filter value.</p> 
     * @return Values <p>Filter value.</p>
     */
    public String [] getValues() {
        return this.Values;
    }

    /**
     * Set <p>Filter value.</p>
     * @param Values <p>Filter value.</p>
     */
    public void setValues(String [] Values) {
        this.Values = Values;
    }

    /**
     * Get <p>Comparison method.</p>
Valid values:
1: Equal to.
6: Not equal to.
7: In list.
8: Not in list.
9: Fuzzy match.
13: Non-fuzzy match. 
     * @return OperatorType <p>Comparison method.</p>
Valid values:
1: Equal to.
6: Not equal to.
7: In list.
8: Not in list.
9: Fuzzy match.
13: Non-fuzzy match.
     */
    public Long getOperatorType() {
        return this.OperatorType;
    }

    /**
     * Set <p>Comparison method.</p>
Valid values:
1: Equal to.
6: Not equal to.
7: In list.
8: Not in list.
9: Fuzzy match.
13: Non-fuzzy match.
     * @param OperatorType <p>Comparison method.</p>
Valid values:
1: Equal to.
6: Not equal to.
7: In list.
8: Not in list.
9: Fuzzy match.
13: Non-fuzzy match.
     */
    public void setOperatorType(Long OperatorType) {
        this.OperatorType = OperatorType;
    }

    public OrganizationLogAccessFilterItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public OrganizationLogAccessFilterItem(OrganizationLogAccessFilterItem source) {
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

