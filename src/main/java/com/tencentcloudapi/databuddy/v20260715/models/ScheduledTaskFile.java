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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ScheduledTaskFile extends AbstractModel {

    /**
    * <p>File identifier, consistent with the FileId in the placeholder [file:FileId/Name] in the Prompt; Only [A-Za-z0-9._-] is supported</p>
    */
    @SerializedName("FileId")
    @Expose
    private String FileId;

    /**
    * <p>File name, consistent with the Name in the placeholder [file:FileId/Name] in the Prompt</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Downloadable COS URL (signature allowed), used only for one-time writing to the sandbox</p>
    */
    @SerializedName("CosUrl")
    @Expose
    private String CosUrl;

    /**
     * Get <p>File identifier, consistent with the FileId in the placeholder [file:FileId/Name] in the Prompt; Only [A-Za-z0-9._-] is supported</p> 
     * @return FileId <p>File identifier, consistent with the FileId in the placeholder [file:FileId/Name] in the Prompt; Only [A-Za-z0-9._-] is supported</p>
     */
    public String getFileId() {
        return this.FileId;
    }

    /**
     * Set <p>File identifier, consistent with the FileId in the placeholder [file:FileId/Name] in the Prompt; Only [A-Za-z0-9._-] is supported</p>
     * @param FileId <p>File identifier, consistent with the FileId in the placeholder [file:FileId/Name] in the Prompt; Only [A-Za-z0-9._-] is supported</p>
     */
    public void setFileId(String FileId) {
        this.FileId = FileId;
    }

    /**
     * Get <p>File name, consistent with the Name in the placeholder [file:FileId/Name] in the Prompt</p> 
     * @return Name <p>File name, consistent with the Name in the placeholder [file:FileId/Name] in the Prompt</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>File name, consistent with the Name in the placeholder [file:FileId/Name] in the Prompt</p>
     * @param Name <p>File name, consistent with the Name in the placeholder [file:FileId/Name] in the Prompt</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Downloadable COS URL (signature allowed), used only for one-time writing to the sandbox</p> 
     * @return CosUrl <p>Downloadable COS URL (signature allowed), used only for one-time writing to the sandbox</p>
     */
    public String getCosUrl() {
        return this.CosUrl;
    }

    /**
     * Set <p>Downloadable COS URL (signature allowed), used only for one-time writing to the sandbox</p>
     * @param CosUrl <p>Downloadable COS URL (signature allowed), used only for one-time writing to the sandbox</p>
     */
    public void setCosUrl(String CosUrl) {
        this.CosUrl = CosUrl;
    }

    public ScheduledTaskFile() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ScheduledTaskFile(ScheduledTaskFile source) {
        if (source.FileId != null) {
            this.FileId = new String(source.FileId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.CosUrl != null) {
            this.CosUrl = new String(source.CosUrl);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FileId", this.FileId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "CosUrl", this.CosUrl);

    }
}

