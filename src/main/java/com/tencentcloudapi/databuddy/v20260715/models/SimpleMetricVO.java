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

public class SimpleMetricVO extends AbstractModel {

    /**
    * Metric ID
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * Metric Name
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Metric label.
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * Metric business caliber.
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * Metric technical caliber.
    */
    @SerializedName("CalculateDescription")
    @Expose
    private String CalculateDescription;

    /**
    * Metric remarks.
    */
    @SerializedName("Note")
    @Expose
    private String Note;

    /**
    * Metric level: 0-Undefined 1-T1 2-T2 3-T3
    */
    @SerializedName("MetricLevel")
    @Expose
    private Long MetricLevel;

    /**
    * Metric type: 0-Simple metric 1-Derived metric 2-Conversion metric 3-Ratio metric 4-Cumulative metric, etc.
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * Technical owner ID.
    */
    @SerializedName("DevelopOwnerId")
    @Expose
    private String DevelopOwnerId;

    /**
    * Technical owner name.
    */
    @SerializedName("DevelopOwnerName")
    @Expose
    private String DevelopOwnerName;

    /**
    * Business owner ID.
    */
    @SerializedName("BusinessOwnerId")
    @Expose
    private String BusinessOwnerId;

    /**
    * Business owner name.
    */
    @SerializedName("BusinessOwnerName")
    @Expose
    private String BusinessOwnerName;

    /**
    * Metadata status: 3-Draft 1-Published 2-Offline
    */
    @SerializedName("MetadataStatus")
    @Expose
    private Long MetadataStatus;

    /**
    * Metric initial index.
    */
    @SerializedName("Index")
    @Expose
    private String Index;

    /**
    * Offset window.
    */
    @SerializedName("OffsetWindow")
    @Expose
    private OffsetWindowVO OffsetWindow;

    /**
    * Metric filter conditions.
    */
    @SerializedName("Filter")
    @Expose
    private String Filter;

    /**
    * Source ID.
    */
    @SerializedName("SourceId")
    @Expose
    private String SourceId;

    /**
    * List of source IDs of dependent metrics.
    */
    @SerializedName("RelatedSourceIdList")
    @Expose
    private String [] RelatedSourceIdList;

    /**
    * <p>Logical view ID (either this or SourceId is required; it has a value when SourceCategory=1)</p>
    */
    @SerializedName("LogicalViewId")
    @Expose
    private String LogicalViewId;

    /**
    * <p>Source type: 0-Data source table 1-Logical view</p>
    */
    @SerializedName("SourceCategory")
    @Expose
    private Long SourceCategory;

    /**
    * <p>List of LogicalViewIds of dependent simple metrics (only derived metrics have values; this is complementary to RelatedSourceIdList: a derived metric can depend on both data table metrics and logical view metrics, so the frontend needs to read both lists to obtain the complete set of dependency sources)</p>
    */
    @SerializedName("RelatedLogicalViewIdList")
    @Expose
    private String [] RelatedLogicalViewIdList;

    /**
     * Get Metric ID 
     * @return Id Metric ID
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set Metric ID
     * @param Id Metric ID
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get Metric Name 
     * @return Name Metric Name
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Metric Name
     * @param Name Metric Name
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Metric label. 
     * @return Label Metric label.
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set Metric label.
     * @param Label Metric label.
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get Metric business caliber. 
     * @return Description Metric business caliber.
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set Metric business caliber.
     * @param Description Metric business caliber.
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get Metric technical caliber. 
     * @return CalculateDescription Metric technical caliber.
     */
    public String getCalculateDescription() {
        return this.CalculateDescription;
    }

    /**
     * Set Metric technical caliber.
     * @param CalculateDescription Metric technical caliber.
     */
    public void setCalculateDescription(String CalculateDescription) {
        this.CalculateDescription = CalculateDescription;
    }

    /**
     * Get Metric remarks. 
     * @return Note Metric remarks.
     */
    public String getNote() {
        return this.Note;
    }

    /**
     * Set Metric remarks.
     * @param Note Metric remarks.
     */
    public void setNote(String Note) {
        this.Note = Note;
    }

    /**
     * Get Metric level: 0-Undefined 1-T1 2-T2 3-T3 
     * @return MetricLevel Metric level: 0-Undefined 1-T1 2-T2 3-T3
     */
    public Long getMetricLevel() {
        return this.MetricLevel;
    }

    /**
     * Set Metric level: 0-Undefined 1-T1 2-T2 3-T3
     * @param MetricLevel Metric level: 0-Undefined 1-T1 2-T2 3-T3
     */
    public void setMetricLevel(Long MetricLevel) {
        this.MetricLevel = MetricLevel;
    }

    /**
     * Get Metric type: 0-Simple metric 1-Derived metric 2-Conversion metric 3-Ratio metric 4-Cumulative metric, etc. 
     * @return Type Metric type: 0-Simple metric 1-Derived metric 2-Conversion metric 3-Ratio metric 4-Cumulative metric, etc.
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set Metric type: 0-Simple metric 1-Derived metric 2-Conversion metric 3-Ratio metric 4-Cumulative metric, etc.
     * @param Type Metric type: 0-Simple metric 1-Derived metric 2-Conversion metric 3-Ratio metric 4-Cumulative metric, etc.
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get Technical owner ID. 
     * @return DevelopOwnerId Technical owner ID.
     */
    public String getDevelopOwnerId() {
        return this.DevelopOwnerId;
    }

    /**
     * Set Technical owner ID.
     * @param DevelopOwnerId Technical owner ID.
     */
    public void setDevelopOwnerId(String DevelopOwnerId) {
        this.DevelopOwnerId = DevelopOwnerId;
    }

    /**
     * Get Technical owner name. 
     * @return DevelopOwnerName Technical owner name.
     */
    public String getDevelopOwnerName() {
        return this.DevelopOwnerName;
    }

    /**
     * Set Technical owner name.
     * @param DevelopOwnerName Technical owner name.
     */
    public void setDevelopOwnerName(String DevelopOwnerName) {
        this.DevelopOwnerName = DevelopOwnerName;
    }

    /**
     * Get Business owner ID. 
     * @return BusinessOwnerId Business owner ID.
     */
    public String getBusinessOwnerId() {
        return this.BusinessOwnerId;
    }

    /**
     * Set Business owner ID.
     * @param BusinessOwnerId Business owner ID.
     */
    public void setBusinessOwnerId(String BusinessOwnerId) {
        this.BusinessOwnerId = BusinessOwnerId;
    }

    /**
     * Get Business owner name. 
     * @return BusinessOwnerName Business owner name.
     */
    public String getBusinessOwnerName() {
        return this.BusinessOwnerName;
    }

    /**
     * Set Business owner name.
     * @param BusinessOwnerName Business owner name.
     */
    public void setBusinessOwnerName(String BusinessOwnerName) {
        this.BusinessOwnerName = BusinessOwnerName;
    }

    /**
     * Get Metadata status: 3-Draft 1-Published 2-Offline 
     * @return MetadataStatus Metadata status: 3-Draft 1-Published 2-Offline
     */
    public Long getMetadataStatus() {
        return this.MetadataStatus;
    }

    /**
     * Set Metadata status: 3-Draft 1-Published 2-Offline
     * @param MetadataStatus Metadata status: 3-Draft 1-Published 2-Offline
     */
    public void setMetadataStatus(Long MetadataStatus) {
        this.MetadataStatus = MetadataStatus;
    }

    /**
     * Get Metric initial index. 
     * @return Index Metric initial index.
     */
    public String getIndex() {
        return this.Index;
    }

    /**
     * Set Metric initial index.
     * @param Index Metric initial index.
     */
    public void setIndex(String Index) {
        this.Index = Index;
    }

    /**
     * Get Offset window. 
     * @return OffsetWindow Offset window.
     */
    public OffsetWindowVO getOffsetWindow() {
        return this.OffsetWindow;
    }

    /**
     * Set Offset window.
     * @param OffsetWindow Offset window.
     */
    public void setOffsetWindow(OffsetWindowVO OffsetWindow) {
        this.OffsetWindow = OffsetWindow;
    }

    /**
     * Get Metric filter conditions. 
     * @return Filter Metric filter conditions.
     */
    public String getFilter() {
        return this.Filter;
    }

    /**
     * Set Metric filter conditions.
     * @param Filter Metric filter conditions.
     */
    public void setFilter(String Filter) {
        this.Filter = Filter;
    }

    /**
     * Get Source ID. 
     * @return SourceId Source ID.
     */
    public String getSourceId() {
        return this.SourceId;
    }

    /**
     * Set Source ID.
     * @param SourceId Source ID.
     */
    public void setSourceId(String SourceId) {
        this.SourceId = SourceId;
    }

    /**
     * Get List of source IDs of dependent metrics. 
     * @return RelatedSourceIdList List of source IDs of dependent metrics.
     */
    public String [] getRelatedSourceIdList() {
        return this.RelatedSourceIdList;
    }

    /**
     * Set List of source IDs of dependent metrics.
     * @param RelatedSourceIdList List of source IDs of dependent metrics.
     */
    public void setRelatedSourceIdList(String [] RelatedSourceIdList) {
        this.RelatedSourceIdList = RelatedSourceIdList;
    }

    /**
     * Get <p>Logical view ID (either this or SourceId is required; it has a value when SourceCategory=1)</p> 
     * @return LogicalViewId <p>Logical view ID (either this or SourceId is required; it has a value when SourceCategory=1)</p>
     */
    public String getLogicalViewId() {
        return this.LogicalViewId;
    }

    /**
     * Set <p>Logical view ID (either this or SourceId is required; it has a value when SourceCategory=1)</p>
     * @param LogicalViewId <p>Logical view ID (either this or SourceId is required; it has a value when SourceCategory=1)</p>
     */
    public void setLogicalViewId(String LogicalViewId) {
        this.LogicalViewId = LogicalViewId;
    }

    /**
     * Get <p>Source type: 0-Data source table 1-Logical view</p> 
     * @return SourceCategory <p>Source type: 0-Data source table 1-Logical view</p>
     */
    public Long getSourceCategory() {
        return this.SourceCategory;
    }

    /**
     * Set <p>Source type: 0-Data source table 1-Logical view</p>
     * @param SourceCategory <p>Source type: 0-Data source table 1-Logical view</p>
     */
    public void setSourceCategory(Long SourceCategory) {
        this.SourceCategory = SourceCategory;
    }

    /**
     * Get <p>List of LogicalViewIds of dependent simple metrics (only derived metrics have values; this is complementary to RelatedSourceIdList: a derived metric can depend on both data table metrics and logical view metrics, so the frontend needs to read both lists to obtain the complete set of dependency sources)</p> 
     * @return RelatedLogicalViewIdList <p>List of LogicalViewIds of dependent simple metrics (only derived metrics have values; this is complementary to RelatedSourceIdList: a derived metric can depend on both data table metrics and logical view metrics, so the frontend needs to read both lists to obtain the complete set of dependency sources)</p>
     */
    public String [] getRelatedLogicalViewIdList() {
        return this.RelatedLogicalViewIdList;
    }

    /**
     * Set <p>List of LogicalViewIds of dependent simple metrics (only derived metrics have values; this is complementary to RelatedSourceIdList: a derived metric can depend on both data table metrics and logical view metrics, so the frontend needs to read both lists to obtain the complete set of dependency sources)</p>
     * @param RelatedLogicalViewIdList <p>List of LogicalViewIds of dependent simple metrics (only derived metrics have values; this is complementary to RelatedSourceIdList: a derived metric can depend on both data table metrics and logical view metrics, so the frontend needs to read both lists to obtain the complete set of dependency sources)</p>
     */
    public void setRelatedLogicalViewIdList(String [] RelatedLogicalViewIdList) {
        this.RelatedLogicalViewIdList = RelatedLogicalViewIdList;
    }

    public SimpleMetricVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SimpleMetricVO(SimpleMetricVO source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.CalculateDescription != null) {
            this.CalculateDescription = new String(source.CalculateDescription);
        }
        if (source.Note != null) {
            this.Note = new String(source.Note);
        }
        if (source.MetricLevel != null) {
            this.MetricLevel = new Long(source.MetricLevel);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.DevelopOwnerId != null) {
            this.DevelopOwnerId = new String(source.DevelopOwnerId);
        }
        if (source.DevelopOwnerName != null) {
            this.DevelopOwnerName = new String(source.DevelopOwnerName);
        }
        if (source.BusinessOwnerId != null) {
            this.BusinessOwnerId = new String(source.BusinessOwnerId);
        }
        if (source.BusinessOwnerName != null) {
            this.BusinessOwnerName = new String(source.BusinessOwnerName);
        }
        if (source.MetadataStatus != null) {
            this.MetadataStatus = new Long(source.MetadataStatus);
        }
        if (source.Index != null) {
            this.Index = new String(source.Index);
        }
        if (source.OffsetWindow != null) {
            this.OffsetWindow = new OffsetWindowVO(source.OffsetWindow);
        }
        if (source.Filter != null) {
            this.Filter = new String(source.Filter);
        }
        if (source.SourceId != null) {
            this.SourceId = new String(source.SourceId);
        }
        if (source.RelatedSourceIdList != null) {
            this.RelatedSourceIdList = new String[source.RelatedSourceIdList.length];
            for (int i = 0; i < source.RelatedSourceIdList.length; i++) {
                this.RelatedSourceIdList[i] = new String(source.RelatedSourceIdList[i]);
            }
        }
        if (source.LogicalViewId != null) {
            this.LogicalViewId = new String(source.LogicalViewId);
        }
        if (source.SourceCategory != null) {
            this.SourceCategory = new Long(source.SourceCategory);
        }
        if (source.RelatedLogicalViewIdList != null) {
            this.RelatedLogicalViewIdList = new String[source.RelatedLogicalViewIdList.length];
            for (int i = 0; i < source.RelatedLogicalViewIdList.length; i++) {
                this.RelatedLogicalViewIdList[i] = new String(source.RelatedLogicalViewIdList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "CalculateDescription", this.CalculateDescription);
        this.setParamSimple(map, prefix + "Note", this.Note);
        this.setParamSimple(map, prefix + "MetricLevel", this.MetricLevel);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "DevelopOwnerId", this.DevelopOwnerId);
        this.setParamSimple(map, prefix + "DevelopOwnerName", this.DevelopOwnerName);
        this.setParamSimple(map, prefix + "BusinessOwnerId", this.BusinessOwnerId);
        this.setParamSimple(map, prefix + "BusinessOwnerName", this.BusinessOwnerName);
        this.setParamSimple(map, prefix + "MetadataStatus", this.MetadataStatus);
        this.setParamSimple(map, prefix + "Index", this.Index);
        this.setParamObj(map, prefix + "OffsetWindow.", this.OffsetWindow);
        this.setParamSimple(map, prefix + "Filter", this.Filter);
        this.setParamSimple(map, prefix + "SourceId", this.SourceId);
        this.setParamArraySimple(map, prefix + "RelatedSourceIdList.", this.RelatedSourceIdList);
        this.setParamSimple(map, prefix + "LogicalViewId", this.LogicalViewId);
        this.setParamSimple(map, prefix + "SourceCategory", this.SourceCategory);
        this.setParamArraySimple(map, prefix + "RelatedLogicalViewIdList.", this.RelatedLogicalViewIdList);

    }
}

