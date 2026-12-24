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

public class KongServicePreview extends AbstractModel {

    /**
    * Service ID.
    */
    @SerializedName("ID")
    @Expose
    private String ID;

    /**
    * Creation time.
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
    * Whether it is editable.
    */
    @SerializedName("Editable")
    @Expose
    private Boolean Editable;

    /**
    * Service name.
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Request path.
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * Tag.
    */
    @SerializedName("Tags")
    @Expose
    private String [] Tags;

    /**
    * Backend configuration.
    */
    @SerializedName("UpstreamInfo")
    @Expose
    private KongUpstreamInfo UpstreamInfo;

    /**
    * Backend type.
    */
    @SerializedName("UpstreamType")
    @Expose
    private String UpstreamType;

    /**
     * Get Service ID. 
     * @return ID Service ID.
     */
    public String getID() {
        return this.ID;
    }

    /**
     * Set Service ID.
     * @param ID Service ID.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Get Creation time. 
     * @return CreatedTime Creation time.
     */
    public String getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set Creation time.
     * @param CreatedTime Creation time.
     */
    public void setCreatedTime(String CreatedTime) {
        this.CreatedTime = CreatedTime;
    }

    /**
     * Get Whether it is editable. 
     * @return Editable Whether it is editable.
     */
    public Boolean getEditable() {
        return this.Editable;
    }

    /**
     * Set Whether it is editable.
     * @param Editable Whether it is editable.
     */
    public void setEditable(Boolean Editable) {
        this.Editable = Editable;
    }

    /**
     * Get Service name. 
     * @return Name Service name.
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Service name.
     * @param Name Service name.
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Request path. 
     * @return Path Request path.
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set Request path.
     * @param Path Request path.
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get Tag. 
     * @return Tags Tag.
     */
    public String [] getTags() {
        return this.Tags;
    }

    /**
     * Set Tag.
     * @param Tags Tag.
     */
    public void setTags(String [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get Backend configuration. 
     * @return UpstreamInfo Backend configuration.
     */
    public KongUpstreamInfo getUpstreamInfo() {
        return this.UpstreamInfo;
    }

    /**
     * Set Backend configuration.
     * @param UpstreamInfo Backend configuration.
     */
    public void setUpstreamInfo(KongUpstreamInfo UpstreamInfo) {
        this.UpstreamInfo = UpstreamInfo;
    }

    /**
     * Get Backend type. 
     * @return UpstreamType Backend type.
     */
    public String getUpstreamType() {
        return this.UpstreamType;
    }

    /**
     * Set Backend type.
     * @param UpstreamType Backend type.
     */
    public void setUpstreamType(String UpstreamType) {
        this.UpstreamType = UpstreamType;
    }

    public KongServicePreview() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public KongServicePreview(KongServicePreview source) {
        if (source.ID != null) {
            this.ID = new String(source.ID);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
        if (source.Editable != null) {
            this.Editable = new Boolean(source.Editable);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Tags != null) {
            this.Tags = new String[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new String(source.Tags[i]);
            }
        }
        if (source.UpstreamInfo != null) {
            this.UpstreamInfo = new KongUpstreamInfo(source.UpstreamInfo);
        }
        if (source.UpstreamType != null) {
            this.UpstreamType = new String(source.UpstreamType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ID", this.ID);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "Editable", this.Editable);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamArraySimple(map, prefix + "Tags.", this.Tags);
        this.setParamObj(map, prefix + "UpstreamInfo.", this.UpstreamInfo);
        this.setParamSimple(map, prefix + "UpstreamType", this.UpstreamType);

    }
}

