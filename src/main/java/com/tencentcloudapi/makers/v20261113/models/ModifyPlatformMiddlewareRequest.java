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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyPlatformMiddlewareRequest extends AbstractModel {

    /**
    * <p>Workspace ID.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Name of the uploaded middleware file.</p>
    */
    @SerializedName("FileName")
    @Expose
    private String FileName;

    /**
    * <p>SourceKey returned by DescribePlatformMiddlewareToken.<br>Before calling this API, make sure to use the above API to query the COS temporary secret key and then upload the middleware content to the platform COS bucket.</p>
    */
    @SerializedName("SourceKey")
    @Expose
    private String SourceKey;

    /**
     * Get <p>Workspace ID.</p> 
     * @return ZoneId <p>Workspace ID.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Workspace ID.</p>
     * @param ZoneId <p>Workspace ID.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>Name of the uploaded middleware file.</p> 
     * @return FileName <p>Name of the uploaded middleware file.</p>
     */
    public String getFileName() {
        return this.FileName;
    }

    /**
     * Set <p>Name of the uploaded middleware file.</p>
     * @param FileName <p>Name of the uploaded middleware file.</p>
     */
    public void setFileName(String FileName) {
        this.FileName = FileName;
    }

    /**
     * Get <p>SourceKey returned by DescribePlatformMiddlewareToken.<br>Before calling this API, make sure to use the above API to query the COS temporary secret key and then upload the middleware content to the platform COS bucket.</p> 
     * @return SourceKey <p>SourceKey returned by DescribePlatformMiddlewareToken.<br>Before calling this API, make sure to use the above API to query the COS temporary secret key and then upload the middleware content to the platform COS bucket.</p>
     */
    public String getSourceKey() {
        return this.SourceKey;
    }

    /**
     * Set <p>SourceKey returned by DescribePlatformMiddlewareToken.<br>Before calling this API, make sure to use the above API to query the COS temporary secret key and then upload the middleware content to the platform COS bucket.</p>
     * @param SourceKey <p>SourceKey returned by DescribePlatformMiddlewareToken.<br>Before calling this API, make sure to use the above API to query the COS temporary secret key and then upload the middleware content to the platform COS bucket.</p>
     */
    public void setSourceKey(String SourceKey) {
        this.SourceKey = SourceKey;
    }

    public ModifyPlatformMiddlewareRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyPlatformMiddlewareRequest(ModifyPlatformMiddlewareRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.FileName != null) {
            this.FileName = new String(source.FileName);
        }
        if (source.SourceKey != null) {
            this.SourceKey = new String(source.SourceKey);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "FileName", this.FileName);
        this.setParamSimple(map, prefix + "SourceKey", this.SourceKey);

    }
}

