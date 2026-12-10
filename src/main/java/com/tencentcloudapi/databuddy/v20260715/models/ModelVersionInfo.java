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

public class ModelVersionInfo extends AbstractModel {

    /**
    * Version
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * Model version uri
    */
    @SerializedName("Uri")
    @Expose
    private String Uri;

    /**
    * Description information
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * Extension parameter.
    */
    @SerializedName("Properties")
    @Expose
    private KVPair [] Properties;

    /**
    * Alias
    */
    @SerializedName("Aliases")
    @Expose
    private String [] Aliases;

    /**
    * Audit information
    */
    @SerializedName("Audit")
    @Expose
    private Audit Audit;

    /**
    * Catalog Name
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * Schema Name
    */
    @SerializedName("SchemaName")
    @Expose
    private String SchemaName;

    /**
    * Model Name
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * Tag list.
    */
    @SerializedName("Tags")
    @Expose
    private AssetTagVote [] Tags;

    /**
    * Globally unique asset ID
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
     * Get Version 
     * @return Version Version
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set Version
     * @param Version Version
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get Model version uri 
     * @return Uri Model version uri
     */
    public String getUri() {
        return this.Uri;
    }

    /**
     * Set Model version uri
     * @param Uri Model version uri
     */
    public void setUri(String Uri) {
        this.Uri = Uri;
    }

    /**
     * Get Description information 
     * @return Comment Description information
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set Description information
     * @param Comment Description information
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get Extension parameter. 
     * @return Properties Extension parameter.
     */
    public KVPair [] getProperties() {
        return this.Properties;
    }

    /**
     * Set Extension parameter.
     * @param Properties Extension parameter.
     */
    public void setProperties(KVPair [] Properties) {
        this.Properties = Properties;
    }

    /**
     * Get Alias 
     * @return Aliases Alias
     */
    public String [] getAliases() {
        return this.Aliases;
    }

    /**
     * Set Alias
     * @param Aliases Alias
     */
    public void setAliases(String [] Aliases) {
        this.Aliases = Aliases;
    }

    /**
     * Get Audit information 
     * @return Audit Audit information
     */
    public Audit getAudit() {
        return this.Audit;
    }

    /**
     * Set Audit information
     * @param Audit Audit information
     */
    public void setAudit(Audit Audit) {
        this.Audit = Audit;
    }

    /**
     * Get Catalog Name 
     * @return CatalogName Catalog Name
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set Catalog Name
     * @param CatalogName Catalog Name
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get Schema Name 
     * @return SchemaName Schema Name
     */
    public String getSchemaName() {
        return this.SchemaName;
    }

    /**
     * Set Schema Name
     * @param SchemaName Schema Name
     */
    public void setSchemaName(String SchemaName) {
        this.SchemaName = SchemaName;
    }

    /**
     * Get Model Name 
     * @return ModelName Model Name
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set Model Name
     * @param ModelName Model Name
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get Tag list. 
     * @return Tags Tag list.
     */
    public AssetTagVote [] getTags() {
        return this.Tags;
    }

    /**
     * Set Tag list.
     * @param Tags Tag list.
     */
    public void setTags(AssetTagVote [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get Globally unique asset ID 
     * @return AssetGuid Globally unique asset ID
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set Globally unique asset ID
     * @param AssetGuid Globally unique asset ID
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    public ModelVersionInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelVersionInfo(ModelVersionInfo source) {
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.Uri != null) {
            this.Uri = new String(source.Uri);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.Properties != null) {
            this.Properties = new KVPair[source.Properties.length];
            for (int i = 0; i < source.Properties.length; i++) {
                this.Properties[i] = new KVPair(source.Properties[i]);
            }
        }
        if (source.Aliases != null) {
            this.Aliases = new String[source.Aliases.length];
            for (int i = 0; i < source.Aliases.length; i++) {
                this.Aliases[i] = new String(source.Aliases[i]);
            }
        }
        if (source.Audit != null) {
            this.Audit = new Audit(source.Audit);
        }
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.SchemaName != null) {
            this.SchemaName = new String(source.SchemaName);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.Tags != null) {
            this.Tags = new AssetTagVote[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new AssetTagVote(source.Tags[i]);
            }
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "Uri", this.Uri);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);
        this.setParamArraySimple(map, prefix + "Aliases.", this.Aliases);
        this.setParamObj(map, prefix + "Audit.", this.Audit);
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "SchemaName", this.SchemaName);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "AssetGuid", this.AssetGuid);

    }
}

