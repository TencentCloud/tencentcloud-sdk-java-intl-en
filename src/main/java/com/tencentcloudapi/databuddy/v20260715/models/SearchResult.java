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

public class SearchResult extends AbstractModel {

    /**
    * <p>Asset full name</p>
    */
    @SerializedName("FullName")
    @Expose
    private String FullName;

    /**
    * <p>Asset global ID</p>
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
    * <p>Unique ID under each asset type</p>
    */
    @SerializedName("AssetId")
    @Expose
    private String AssetId;

    /**
    * <p>Asset name</p>
    */
    @SerializedName("AssetName")
    @Expose
    private String AssetName;

    /**
    * <p>Asset type. See EntityType returned by ListEntityTypeMetas</p>
    */
    @SerializedName("AssetType")
    @Expose
    private String AssetType;

    /**
    * <p>User activity</p>
    */
    @SerializedName("UserActivityInfo")
    @Expose
    private UserActivityInfo UserActivityInfo;

    /**
    * <p>Popularity. Valid values: 1, 2, 3, and 4</p>
    */
    @SerializedName("Popularity")
    @Expose
    private String Popularity;

    /**
    * <p>Asset tag</p>
    */
    @SerializedName("Tags")
    @Expose
    private TagInfo [] Tags;

    /**
    * <p>Owner</p>
    */
    @SerializedName("Owner")
    @Expose
    private Owner Owner;

    /**
    * <p>Last updated time, in milliseconds timestamp</p>
    */
    @SerializedName("ModifiedTime")
    @Expose
    private String ModifiedTime;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * <p>Workspace ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Workspace folder path (deprecated)</p>
    */
    @SerializedName("WorkspaceFolderPath")
    @Expose
    private String WorkspaceFolderPath;

    /**
    * <p>Highlight (deprecated)</p>
    */
    @SerializedName("Highlighting")
    @Expose
    private Highlighting [] Highlighting;

    /**
    * <p>Extended information of various assets</p>
    */
    @SerializedName("Properties")
    @Expose
    private KVPair [] Properties;

    /**
    * <p>Workspace folder path</p>
    */
    @SerializedName("WorkspacePath")
    @Expose
    private String WorkspacePath;

    /**
    * <p>Field information</p>
    */
    @SerializedName("FieldInfo")
    @Expose
    private FieldInfo [] FieldInfo;

    /**
    * <p>Deprecated</p>
    */
    @SerializedName("SignalLevel")
    @Expose
    private String SignalLevel;

    /**
    * <p>Popularity</p>
    */
    @SerializedName("PopularityQuantity")
    @Expose
    private String PopularityQuantity;

    /**
    * <p>Highlight</p>
    */
    @SerializedName("HighlightingInfo")
    @Expose
    private HighlightingInfo HighlightingInfo;

    /**
    * <p>List of field labels. It returns the label information of all fields under the asset for displaying field-level labels. Each item contains LabelId, LabelName, LabelType, FieldName, and FieldType.</p>
    */
    @SerializedName("FieldTags")
    @Expose
    private FieldTagInfo [] FieldTags;

    /**
    * <p>List of asset aliases. Use case: Only business assets such as metrics and semantic models support multiple aliases, while other asset types return an empty list. The frontend can display aliases after the asset name in the format of [Alias1, Alias2].</p>
    */
    @SerializedName("Aliases")
    @Expose
    private String [] Aliases;

    /**
    * <p>Source of asset metadata. Valid values: METALAKE (professional edition tclake) / CONNECTION (analytical edition Linked Catalog) / SETATS (Setats metadata). This field is returned only for catalog assets (CATALOG/SCHEMA/TABLE/VIEW/MODEL/VOLUME/FUNCTION/TABLE_COLUMN). For non-catalog assets, this field is an empty string.</p>
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
     * Get <p>Asset full name</p> 
     * @return FullName <p>Asset full name</p>
     */
    public String getFullName() {
        return this.FullName;
    }

    /**
     * Set <p>Asset full name</p>
     * @param FullName <p>Asset full name</p>
     */
    public void setFullName(String FullName) {
        this.FullName = FullName;
    }

    /**
     * Get <p>Asset global ID</p> 
     * @return AssetGuid <p>Asset global ID</p>
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set <p>Asset global ID</p>
     * @param AssetGuid <p>Asset global ID</p>
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    /**
     * Get <p>Unique ID under each asset type</p> 
     * @return AssetId <p>Unique ID under each asset type</p>
     */
    public String getAssetId() {
        return this.AssetId;
    }

    /**
     * Set <p>Unique ID under each asset type</p>
     * @param AssetId <p>Unique ID under each asset type</p>
     */
    public void setAssetId(String AssetId) {
        this.AssetId = AssetId;
    }

    /**
     * Get <p>Asset name</p> 
     * @return AssetName <p>Asset name</p>
     */
    public String getAssetName() {
        return this.AssetName;
    }

    /**
     * Set <p>Asset name</p>
     * @param AssetName <p>Asset name</p>
     */
    public void setAssetName(String AssetName) {
        this.AssetName = AssetName;
    }

    /**
     * Get <p>Asset type. See EntityType returned by ListEntityTypeMetas</p> 
     * @return AssetType <p>Asset type. See EntityType returned by ListEntityTypeMetas</p>
     */
    public String getAssetType() {
        return this.AssetType;
    }

    /**
     * Set <p>Asset type. See EntityType returned by ListEntityTypeMetas</p>
     * @param AssetType <p>Asset type. See EntityType returned by ListEntityTypeMetas</p>
     */
    public void setAssetType(String AssetType) {
        this.AssetType = AssetType;
    }

    /**
     * Get <p>User activity</p> 
     * @return UserActivityInfo <p>User activity</p>
     */
    public UserActivityInfo getUserActivityInfo() {
        return this.UserActivityInfo;
    }

    /**
     * Set <p>User activity</p>
     * @param UserActivityInfo <p>User activity</p>
     */
    public void setUserActivityInfo(UserActivityInfo UserActivityInfo) {
        this.UserActivityInfo = UserActivityInfo;
    }

    /**
     * Get <p>Popularity. Valid values: 1, 2, 3, and 4</p> 
     * @return Popularity <p>Popularity. Valid values: 1, 2, 3, and 4</p>
     */
    public String getPopularity() {
        return this.Popularity;
    }

    /**
     * Set <p>Popularity. Valid values: 1, 2, 3, and 4</p>
     * @param Popularity <p>Popularity. Valid values: 1, 2, 3, and 4</p>
     */
    public void setPopularity(String Popularity) {
        this.Popularity = Popularity;
    }

    /**
     * Get <p>Asset tag</p> 
     * @return Tags <p>Asset tag</p>
     */
    public TagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Asset tag</p>
     * @param Tags <p>Asset tag</p>
     */
    public void setTags(TagInfo [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Owner</p> 
     * @return Owner <p>Owner</p>
     */
    public Owner getOwner() {
        return this.Owner;
    }

    /**
     * Set <p>Owner</p>
     * @param Owner <p>Owner</p>
     */
    public void setOwner(Owner Owner) {
        this.Owner = Owner;
    }

    /**
     * Get <p>Last updated time, in milliseconds timestamp</p> 
     * @return ModifiedTime <p>Last updated time, in milliseconds timestamp</p>
     */
    public String getModifiedTime() {
        return this.ModifiedTime;
    }

    /**
     * Set <p>Last updated time, in milliseconds timestamp</p>
     * @param ModifiedTime <p>Last updated time, in milliseconds timestamp</p>
     */
    public void setModifiedTime(String ModifiedTime) {
        this.ModifiedTime = ModifiedTime;
    }

    /**
     * Get <p>Description.</p> 
     * @return Comment <p>Description.</p>
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set <p>Description.</p>
     * @param Comment <p>Description.</p>
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get <p>Workspace ID</p> 
     * @return WorkspaceId <p>Workspace ID</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID</p>
     * @param WorkspaceId <p>Workspace ID</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Workspace folder path (deprecated)</p> 
     * @return WorkspaceFolderPath <p>Workspace folder path (deprecated)</p>
     */
    public String getWorkspaceFolderPath() {
        return this.WorkspaceFolderPath;
    }

    /**
     * Set <p>Workspace folder path (deprecated)</p>
     * @param WorkspaceFolderPath <p>Workspace folder path (deprecated)</p>
     */
    public void setWorkspaceFolderPath(String WorkspaceFolderPath) {
        this.WorkspaceFolderPath = WorkspaceFolderPath;
    }

    /**
     * Get <p>Highlight (deprecated)</p> 
     * @return Highlighting <p>Highlight (deprecated)</p>
     */
    public Highlighting [] getHighlighting() {
        return this.Highlighting;
    }

    /**
     * Set <p>Highlight (deprecated)</p>
     * @param Highlighting <p>Highlight (deprecated)</p>
     */
    public void setHighlighting(Highlighting [] Highlighting) {
        this.Highlighting = Highlighting;
    }

    /**
     * Get <p>Extended information of various assets</p> 
     * @return Properties <p>Extended information of various assets</p>
     */
    public KVPair [] getProperties() {
        return this.Properties;
    }

    /**
     * Set <p>Extended information of various assets</p>
     * @param Properties <p>Extended information of various assets</p>
     */
    public void setProperties(KVPair [] Properties) {
        this.Properties = Properties;
    }

    /**
     * Get <p>Workspace folder path</p> 
     * @return WorkspacePath <p>Workspace folder path</p>
     */
    public String getWorkspacePath() {
        return this.WorkspacePath;
    }

    /**
     * Set <p>Workspace folder path</p>
     * @param WorkspacePath <p>Workspace folder path</p>
     */
    public void setWorkspacePath(String WorkspacePath) {
        this.WorkspacePath = WorkspacePath;
    }

    /**
     * Get <p>Field information</p> 
     * @return FieldInfo <p>Field information</p>
     */
    public FieldInfo [] getFieldInfo() {
        return this.FieldInfo;
    }

    /**
     * Set <p>Field information</p>
     * @param FieldInfo <p>Field information</p>
     */
    public void setFieldInfo(FieldInfo [] FieldInfo) {
        this.FieldInfo = FieldInfo;
    }

    /**
     * Get <p>Deprecated</p> 
     * @return SignalLevel <p>Deprecated</p>
     */
    public String getSignalLevel() {
        return this.SignalLevel;
    }

    /**
     * Set <p>Deprecated</p>
     * @param SignalLevel <p>Deprecated</p>
     */
    public void setSignalLevel(String SignalLevel) {
        this.SignalLevel = SignalLevel;
    }

    /**
     * Get <p>Popularity</p> 
     * @return PopularityQuantity <p>Popularity</p>
     */
    public String getPopularityQuantity() {
        return this.PopularityQuantity;
    }

    /**
     * Set <p>Popularity</p>
     * @param PopularityQuantity <p>Popularity</p>
     */
    public void setPopularityQuantity(String PopularityQuantity) {
        this.PopularityQuantity = PopularityQuantity;
    }

    /**
     * Get <p>Highlight</p> 
     * @return HighlightingInfo <p>Highlight</p>
     */
    public HighlightingInfo getHighlightingInfo() {
        return this.HighlightingInfo;
    }

    /**
     * Set <p>Highlight</p>
     * @param HighlightingInfo <p>Highlight</p>
     */
    public void setHighlightingInfo(HighlightingInfo HighlightingInfo) {
        this.HighlightingInfo = HighlightingInfo;
    }

    /**
     * Get <p>List of field labels. It returns the label information of all fields under the asset for displaying field-level labels. Each item contains LabelId, LabelName, LabelType, FieldName, and FieldType.</p> 
     * @return FieldTags <p>List of field labels. It returns the label information of all fields under the asset for displaying field-level labels. Each item contains LabelId, LabelName, LabelType, FieldName, and FieldType.</p>
     */
    public FieldTagInfo [] getFieldTags() {
        return this.FieldTags;
    }

    /**
     * Set <p>List of field labels. It returns the label information of all fields under the asset for displaying field-level labels. Each item contains LabelId, LabelName, LabelType, FieldName, and FieldType.</p>
     * @param FieldTags <p>List of field labels. It returns the label information of all fields under the asset for displaying field-level labels. Each item contains LabelId, LabelName, LabelType, FieldName, and FieldType.</p>
     */
    public void setFieldTags(FieldTagInfo [] FieldTags) {
        this.FieldTags = FieldTags;
    }

    /**
     * Get <p>List of asset aliases. Use case: Only business assets such as metrics and semantic models support multiple aliases, while other asset types return an empty list. The frontend can display aliases after the asset name in the format of [Alias1, Alias2].</p> 
     * @return Aliases <p>List of asset aliases. Use case: Only business assets such as metrics and semantic models support multiple aliases, while other asset types return an empty list. The frontend can display aliases after the asset name in the format of [Alias1, Alias2].</p>
     */
    public String [] getAliases() {
        return this.Aliases;
    }

    /**
     * Set <p>List of asset aliases. Use case: Only business assets such as metrics and semantic models support multiple aliases, while other asset types return an empty list. The frontend can display aliases after the asset name in the format of [Alias1, Alias2].</p>
     * @param Aliases <p>List of asset aliases. Use case: Only business assets such as metrics and semantic models support multiple aliases, while other asset types return an empty list. The frontend can display aliases after the asset name in the format of [Alias1, Alias2].</p>
     */
    public void setAliases(String [] Aliases) {
        this.Aliases = Aliases;
    }

    /**
     * Get <p>Source of asset metadata. Valid values: METALAKE (professional edition tclake) / CONNECTION (analytical edition Linked Catalog) / SETATS (Setats metadata). This field is returned only for catalog assets (CATALOG/SCHEMA/TABLE/VIEW/MODEL/VOLUME/FUNCTION/TABLE_COLUMN). For non-catalog assets, this field is an empty string.</p> 
     * @return CatalogSource <p>Source of asset metadata. Valid values: METALAKE (professional edition tclake) / CONNECTION (analytical edition Linked Catalog) / SETATS (Setats metadata). This field is returned only for catalog assets (CATALOG/SCHEMA/TABLE/VIEW/MODEL/VOLUME/FUNCTION/TABLE_COLUMN). For non-catalog assets, this field is an empty string.</p>
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>Source of asset metadata. Valid values: METALAKE (professional edition tclake) / CONNECTION (analytical edition Linked Catalog) / SETATS (Setats metadata). This field is returned only for catalog assets (CATALOG/SCHEMA/TABLE/VIEW/MODEL/VOLUME/FUNCTION/TABLE_COLUMN). For non-catalog assets, this field is an empty string.</p>
     * @param CatalogSource <p>Source of asset metadata. Valid values: METALAKE (professional edition tclake) / CONNECTION (analytical edition Linked Catalog) / SETATS (Setats metadata). This field is returned only for catalog assets (CATALOG/SCHEMA/TABLE/VIEW/MODEL/VOLUME/FUNCTION/TABLE_COLUMN). For non-catalog assets, this field is an empty string.</p>
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    public SearchResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SearchResult(SearchResult source) {
        if (source.FullName != null) {
            this.FullName = new String(source.FullName);
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
        if (source.AssetId != null) {
            this.AssetId = new String(source.AssetId);
        }
        if (source.AssetName != null) {
            this.AssetName = new String(source.AssetName);
        }
        if (source.AssetType != null) {
            this.AssetType = new String(source.AssetType);
        }
        if (source.UserActivityInfo != null) {
            this.UserActivityInfo = new UserActivityInfo(source.UserActivityInfo);
        }
        if (source.Popularity != null) {
            this.Popularity = new String(source.Popularity);
        }
        if (source.Tags != null) {
            this.Tags = new TagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagInfo(source.Tags[i]);
            }
        }
        if (source.Owner != null) {
            this.Owner = new Owner(source.Owner);
        }
        if (source.ModifiedTime != null) {
            this.ModifiedTime = new String(source.ModifiedTime);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.WorkspaceFolderPath != null) {
            this.WorkspaceFolderPath = new String(source.WorkspaceFolderPath);
        }
        if (source.Highlighting != null) {
            this.Highlighting = new Highlighting[source.Highlighting.length];
            for (int i = 0; i < source.Highlighting.length; i++) {
                this.Highlighting[i] = new Highlighting(source.Highlighting[i]);
            }
        }
        if (source.Properties != null) {
            this.Properties = new KVPair[source.Properties.length];
            for (int i = 0; i < source.Properties.length; i++) {
                this.Properties[i] = new KVPair(source.Properties[i]);
            }
        }
        if (source.WorkspacePath != null) {
            this.WorkspacePath = new String(source.WorkspacePath);
        }
        if (source.FieldInfo != null) {
            this.FieldInfo = new FieldInfo[source.FieldInfo.length];
            for (int i = 0; i < source.FieldInfo.length; i++) {
                this.FieldInfo[i] = new FieldInfo(source.FieldInfo[i]);
            }
        }
        if (source.SignalLevel != null) {
            this.SignalLevel = new String(source.SignalLevel);
        }
        if (source.PopularityQuantity != null) {
            this.PopularityQuantity = new String(source.PopularityQuantity);
        }
        if (source.HighlightingInfo != null) {
            this.HighlightingInfo = new HighlightingInfo(source.HighlightingInfo);
        }
        if (source.FieldTags != null) {
            this.FieldTags = new FieldTagInfo[source.FieldTags.length];
            for (int i = 0; i < source.FieldTags.length; i++) {
                this.FieldTags[i] = new FieldTagInfo(source.FieldTags[i]);
            }
        }
        if (source.Aliases != null) {
            this.Aliases = new String[source.Aliases.length];
            for (int i = 0; i < source.Aliases.length; i++) {
                this.Aliases[i] = new String(source.Aliases[i]);
            }
        }
        if (source.CatalogSource != null) {
            this.CatalogSource = new String(source.CatalogSource);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FullName", this.FullName);
        this.setParamSimple(map, prefix + "AssetGuid", this.AssetGuid);
        this.setParamSimple(map, prefix + "AssetId", this.AssetId);
        this.setParamSimple(map, prefix + "AssetName", this.AssetName);
        this.setParamSimple(map, prefix + "AssetType", this.AssetType);
        this.setParamObj(map, prefix + "UserActivityInfo.", this.UserActivityInfo);
        this.setParamSimple(map, prefix + "Popularity", this.Popularity);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamObj(map, prefix + "Owner.", this.Owner);
        this.setParamSimple(map, prefix + "ModifiedTime", this.ModifiedTime);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "WorkspaceFolderPath", this.WorkspaceFolderPath);
        this.setParamArrayObj(map, prefix + "Highlighting.", this.Highlighting);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);
        this.setParamSimple(map, prefix + "WorkspacePath", this.WorkspacePath);
        this.setParamArrayObj(map, prefix + "FieldInfo.", this.FieldInfo);
        this.setParamSimple(map, prefix + "SignalLevel", this.SignalLevel);
        this.setParamSimple(map, prefix + "PopularityQuantity", this.PopularityQuantity);
        this.setParamObj(map, prefix + "HighlightingInfo.", this.HighlightingInfo);
        this.setParamArrayObj(map, prefix + "FieldTags.", this.FieldTags);
        this.setParamArraySimple(map, prefix + "Aliases.", this.Aliases);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);

    }
}

