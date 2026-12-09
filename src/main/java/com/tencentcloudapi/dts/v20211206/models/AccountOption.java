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
package com.tencentcloudapi.dts.v20211206.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AccountOption extends AbstractModel {

    /**
    * <p>Source account</p>
    */
    @SerializedName("SrcAccount")
    @Expose
    private String SrcAccount;

    /**
    * <p>Permissions of the source account</p>
    */
    @SerializedName("SrcGrants")
    @Expose
    private String SrcGrants;

    /**
    * <p>Target account</p>
    */
    @SerializedName("DstAccount")
    @Expose
    private String DstAccount;

    /**
    * <p>Permissions of the target account</p>
    */
    @SerializedName("DstGrants")
    @Expose
    private String DstGrants;

    /**
     * Get <p>Source account</p> 
     * @return SrcAccount <p>Source account</p>
     */
    public String getSrcAccount() {
        return this.SrcAccount;
    }

    /**
     * Set <p>Source account</p>
     * @param SrcAccount <p>Source account</p>
     */
    public void setSrcAccount(String SrcAccount) {
        this.SrcAccount = SrcAccount;
    }

    /**
     * Get <p>Permissions of the source account</p> 
     * @return SrcGrants <p>Permissions of the source account</p>
     */
    public String getSrcGrants() {
        return this.SrcGrants;
    }

    /**
     * Set <p>Permissions of the source account</p>
     * @param SrcGrants <p>Permissions of the source account</p>
     */
    public void setSrcGrants(String SrcGrants) {
        this.SrcGrants = SrcGrants;
    }

    /**
     * Get <p>Target account</p> 
     * @return DstAccount <p>Target account</p>
     */
    public String getDstAccount() {
        return this.DstAccount;
    }

    /**
     * Set <p>Target account</p>
     * @param DstAccount <p>Target account</p>
     */
    public void setDstAccount(String DstAccount) {
        this.DstAccount = DstAccount;
    }

    /**
     * Get <p>Permissions of the target account</p> 
     * @return DstGrants <p>Permissions of the target account</p>
     */
    public String getDstGrants() {
        return this.DstGrants;
    }

    /**
     * Set <p>Permissions of the target account</p>
     * @param DstGrants <p>Permissions of the target account</p>
     */
    public void setDstGrants(String DstGrants) {
        this.DstGrants = DstGrants;
    }

    public AccountOption() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AccountOption(AccountOption source) {
        if (source.SrcAccount != null) {
            this.SrcAccount = new String(source.SrcAccount);
        }
        if (source.SrcGrants != null) {
            this.SrcGrants = new String(source.SrcGrants);
        }
        if (source.DstAccount != null) {
            this.DstAccount = new String(source.DstAccount);
        }
        if (source.DstGrants != null) {
            this.DstGrants = new String(source.DstGrants);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SrcAccount", this.SrcAccount);
        this.setParamSimple(map, prefix + "SrcGrants", this.SrcGrants);
        this.setParamSimple(map, prefix + "DstAccount", this.DstAccount);
        this.setParamSimple(map, prefix + "DstGrants", this.DstGrants);

    }
}

