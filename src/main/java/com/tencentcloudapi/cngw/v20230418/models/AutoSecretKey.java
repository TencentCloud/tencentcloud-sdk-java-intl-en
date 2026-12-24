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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AutoSecretKey extends AbstractModel {

    /**
    * <p>Secret key name, 2-60 characters.</p><p>The character set is the same as that in "Key Management-Create Key" (Chinese, English, digits, underscores, and hyphens). The -share suffix is not allowed, and duplicate names are not allowed within the same gateway.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Secret key description. Length ≤ 200. Can be empty.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Validity configuration for consumer private API keys. Supported only when the gateway version is &gt;= 3.9.9. If omitted, the default is 90 days in Asia/Shanghai (subject to server-side policy limits). For older versions, omission still means permanent, while explicitly passing this parameter is rejected. Cannot be null. Client-side expiration timestamps are not accepted.</p>
    */
    @SerializedName("Validity")
    @Expose
    private APIKeyValidity Validity;

    /**
     * Get <p>Secret key name, 2-60 characters.</p><p>The character set is the same as that in "Key Management-Create Key" (Chinese, English, digits, underscores, and hyphens). The -share suffix is not allowed, and duplicate names are not allowed within the same gateway.</p> 
     * @return Name <p>Secret key name, 2-60 characters.</p><p>The character set is the same as that in "Key Management-Create Key" (Chinese, English, digits, underscores, and hyphens). The -share suffix is not allowed, and duplicate names are not allowed within the same gateway.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Secret key name, 2-60 characters.</p><p>The character set is the same as that in "Key Management-Create Key" (Chinese, English, digits, underscores, and hyphens). The -share suffix is not allowed, and duplicate names are not allowed within the same gateway.</p>
     * @param Name <p>Secret key name, 2-60 characters.</p><p>The character set is the same as that in "Key Management-Create Key" (Chinese, English, digits, underscores, and hyphens). The -share suffix is not allowed, and duplicate names are not allowed within the same gateway.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Secret key description. Length ≤ 200. Can be empty.</p> 
     * @return Description <p>Secret key description. Length ≤ 200. Can be empty.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Secret key description. Length ≤ 200. Can be empty.</p>
     * @param Description <p>Secret key description. Length ≤ 200. Can be empty.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Validity configuration for consumer private API keys. Supported only when the gateway version is &gt;= 3.9.9. If omitted, the default is 90 days in Asia/Shanghai (subject to server-side policy limits). For older versions, omission still means permanent, while explicitly passing this parameter is rejected. Cannot be null. Client-side expiration timestamps are not accepted.</p> 
     * @return Validity <p>Validity configuration for consumer private API keys. Supported only when the gateway version is &gt;= 3.9.9. If omitted, the default is 90 days in Asia/Shanghai (subject to server-side policy limits). For older versions, omission still means permanent, while explicitly passing this parameter is rejected. Cannot be null. Client-side expiration timestamps are not accepted.</p>
     */
    public APIKeyValidity getValidity() {
        return this.Validity;
    }

    /**
     * Set <p>Validity configuration for consumer private API keys. Supported only when the gateway version is &gt;= 3.9.9. If omitted, the default is 90 days in Asia/Shanghai (subject to server-side policy limits). For older versions, omission still means permanent, while explicitly passing this parameter is rejected. Cannot be null. Client-side expiration timestamps are not accepted.</p>
     * @param Validity <p>Validity configuration for consumer private API keys. Supported only when the gateway version is &gt;= 3.9.9. If omitted, the default is 90 days in Asia/Shanghai (subject to server-side policy limits). For older versions, omission still means permanent, while explicitly passing this parameter is rejected. Cannot be null. Client-side expiration timestamps are not accepted.</p>
     */
    public void setValidity(APIKeyValidity Validity) {
        this.Validity = Validity;
    }

    public AutoSecretKey() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AutoSecretKey(AutoSecretKey source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Validity != null) {
            this.Validity = new APIKeyValidity(source.Validity);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamObj(map, prefix + "Validity.", this.Validity);

    }
}

