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

public class MiddlewareScript extends AbstractModel {

    /**
    * <p>Workspace ID.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Middleware file name.</p>
    */
    @SerializedName("FileName")
    @Expose
    private String FileName;

    /**
    * <p>Middleware file size.</p>
    */
    @SerializedName("FileSize")
    @Expose
    private Long FileSize;

    /**
    * <p>Last upload time.</p>
    */
    @SerializedName("ModifiedOn")
    @Expose
    private String ModifiedOn;

    /**
    * <p>Middleware activation status.</p>
    */
    @SerializedName("Published")
    @Expose
    private Boolean Published;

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
     * Get <p>Middleware file name.</p> 
     * @return FileName <p>Middleware file name.</p>
     */
    public String getFileName() {
        return this.FileName;
    }

    /**
     * Set <p>Middleware file name.</p>
     * @param FileName <p>Middleware file name.</p>
     */
    public void setFileName(String FileName) {
        this.FileName = FileName;
    }

    /**
     * Get <p>Middleware file size.</p> 
     * @return FileSize <p>Middleware file size.</p>
     */
    public Long getFileSize() {
        return this.FileSize;
    }

    /**
     * Set <p>Middleware file size.</p>
     * @param FileSize <p>Middleware file size.</p>
     */
    public void setFileSize(Long FileSize) {
        this.FileSize = FileSize;
    }

    /**
     * Get <p>Last upload time.</p> 
     * @return ModifiedOn <p>Last upload time.</p>
     */
    public String getModifiedOn() {
        return this.ModifiedOn;
    }

    /**
     * Set <p>Last upload time.</p>
     * @param ModifiedOn <p>Last upload time.</p>
     */
    public void setModifiedOn(String ModifiedOn) {
        this.ModifiedOn = ModifiedOn;
    }

    /**
     * Get <p>Middleware activation status.</p> 
     * @return Published <p>Middleware activation status.</p>
     */
    public Boolean getPublished() {
        return this.Published;
    }

    /**
     * Set <p>Middleware activation status.</p>
     * @param Published <p>Middleware activation status.</p>
     */
    public void setPublished(Boolean Published) {
        this.Published = Published;
    }

    public MiddlewareScript() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MiddlewareScript(MiddlewareScript source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.FileName != null) {
            this.FileName = new String(source.FileName);
        }
        if (source.FileSize != null) {
            this.FileSize = new Long(source.FileSize);
        }
        if (source.ModifiedOn != null) {
            this.ModifiedOn = new String(source.ModifiedOn);
        }
        if (source.Published != null) {
            this.Published = new Boolean(source.Published);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "FileName", this.FileName);
        this.setParamSimple(map, prefix + "FileSize", this.FileSize);
        this.setParamSimple(map, prefix + "ModifiedOn", this.ModifiedOn);
        this.setParamSimple(map, prefix + "Published", this.Published);

    }
}

