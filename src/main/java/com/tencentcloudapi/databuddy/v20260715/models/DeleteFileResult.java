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

public class DeleteFileResult extends AbstractModel {

    /**
    * <p>ID of the deleted file</p>
    */
    @SerializedName("FileId")
    @Expose
    private String FileId;

    /**
    * <p>Whether the deletion is successful</p>
    */
    @SerializedName("Status")
    @Expose
    private Boolean Status;

    /**
     * Get <p>ID of the deleted file</p> 
     * @return FileId <p>ID of the deleted file</p>
     */
    public String getFileId() {
        return this.FileId;
    }

    /**
     * Set <p>ID of the deleted file</p>
     * @param FileId <p>ID of the deleted file</p>
     */
    public void setFileId(String FileId) {
        this.FileId = FileId;
    }

    /**
     * Get <p>Whether the deletion is successful</p> 
     * @return Status <p>Whether the deletion is successful</p>
     */
    public Boolean getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Whether the deletion is successful</p>
     * @param Status <p>Whether the deletion is successful</p>
     */
    public void setStatus(Boolean Status) {
        this.Status = Status;
    }

    public DeleteFileResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteFileResult(DeleteFileResult source) {
        if (source.FileId != null) {
            this.FileId = new String(source.FileId);
        }
        if (source.Status != null) {
            this.Status = new Boolean(source.Status);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FileId", this.FileId);
        this.setParamSimple(map, prefix + "Status", this.Status);

    }
}

