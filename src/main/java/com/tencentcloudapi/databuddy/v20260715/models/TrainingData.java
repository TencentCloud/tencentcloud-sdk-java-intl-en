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

public class TrainingData extends AbstractModel {

    /**
    * Catalog name
    */
    @SerializedName("Catalog")
    @Expose
    private String Catalog;

    /**
    * Schema name
    */
    @SerializedName("Schema")
    @Expose
    private String Schema;

    /**
    * Table name
    */
    @SerializedName("Table")
    @Expose
    private String Table;

    /**
    * Target label column
    */
    @SerializedName("TargetLabel")
    @Expose
    private Label TargetLabel;

    /**
    * Ignored columns
    */
    @SerializedName("DiscardedLabels")
    @Expose
    private Label [] DiscardedLabels;

    /**
    * Prediction column
    */
    @SerializedName("PredictionLabel")
    @Expose
    private Label PredictionLabel;

    /**
    * Time interval unit
    */
    @SerializedName("EvaluationInterval")
    @Expose
    private String EvaluationInterval;

    /**
    * Time series step size
    */
    @SerializedName("ForecastHorizon")
    @Expose
    private Long ForecastHorizon;

    /**
    * Result set Catalog name
    */
    @SerializedName("StorageCatalog")
    @Expose
    private String StorageCatalog;

    /**
    * Result set Schema name
    */
    @SerializedName("StorageSchema")
    @Expose
    private String StorageSchema;

    /**
    * Result set Table name
    */
    @SerializedName("StorageTable")
    @Expose
    private String StorageTable;

    /**
    * Selected columns
    */
    @SerializedName("SelectedLabels")
    @Expose
    private Label [] SelectedLabels;

    /**
    * Feature lookup configuration
    */
    @SerializedName("FeatureLookup")
    @Expose
    private FeatureLookup [] FeatureLookup;

    /**
     * Get Catalog name 
     * @return Catalog Catalog name
     */
    public String getCatalog() {
        return this.Catalog;
    }

    /**
     * Set Catalog name
     * @param Catalog Catalog name
     */
    public void setCatalog(String Catalog) {
        this.Catalog = Catalog;
    }

    /**
     * Get Schema name 
     * @return Schema Schema name
     */
    public String getSchema() {
        return this.Schema;
    }

    /**
     * Set Schema name
     * @param Schema Schema name
     */
    public void setSchema(String Schema) {
        this.Schema = Schema;
    }

    /**
     * Get Table name 
     * @return Table Table name
     */
    public String getTable() {
        return this.Table;
    }

    /**
     * Set Table name
     * @param Table Table name
     */
    public void setTable(String Table) {
        this.Table = Table;
    }

    /**
     * Get Target label column 
     * @return TargetLabel Target label column
     */
    public Label getTargetLabel() {
        return this.TargetLabel;
    }

    /**
     * Set Target label column
     * @param TargetLabel Target label column
     */
    public void setTargetLabel(Label TargetLabel) {
        this.TargetLabel = TargetLabel;
    }

    /**
     * Get Ignored columns 
     * @return DiscardedLabels Ignored columns
     */
    public Label [] getDiscardedLabels() {
        return this.DiscardedLabels;
    }

    /**
     * Set Ignored columns
     * @param DiscardedLabels Ignored columns
     */
    public void setDiscardedLabels(Label [] DiscardedLabels) {
        this.DiscardedLabels = DiscardedLabels;
    }

    /**
     * Get Prediction column 
     * @return PredictionLabel Prediction column
     */
    public Label getPredictionLabel() {
        return this.PredictionLabel;
    }

    /**
     * Set Prediction column
     * @param PredictionLabel Prediction column
     */
    public void setPredictionLabel(Label PredictionLabel) {
        this.PredictionLabel = PredictionLabel;
    }

    /**
     * Get Time interval unit 
     * @return EvaluationInterval Time interval unit
     */
    public String getEvaluationInterval() {
        return this.EvaluationInterval;
    }

    /**
     * Set Time interval unit
     * @param EvaluationInterval Time interval unit
     */
    public void setEvaluationInterval(String EvaluationInterval) {
        this.EvaluationInterval = EvaluationInterval;
    }

    /**
     * Get Time series step size 
     * @return ForecastHorizon Time series step size
     */
    public Long getForecastHorizon() {
        return this.ForecastHorizon;
    }

    /**
     * Set Time series step size
     * @param ForecastHorizon Time series step size
     */
    public void setForecastHorizon(Long ForecastHorizon) {
        this.ForecastHorizon = ForecastHorizon;
    }

    /**
     * Get Result set Catalog name 
     * @return StorageCatalog Result set Catalog name
     */
    public String getStorageCatalog() {
        return this.StorageCatalog;
    }

    /**
     * Set Result set Catalog name
     * @param StorageCatalog Result set Catalog name
     */
    public void setStorageCatalog(String StorageCatalog) {
        this.StorageCatalog = StorageCatalog;
    }

    /**
     * Get Result set Schema name 
     * @return StorageSchema Result set Schema name
     */
    public String getStorageSchema() {
        return this.StorageSchema;
    }

    /**
     * Set Result set Schema name
     * @param StorageSchema Result set Schema name
     */
    public void setStorageSchema(String StorageSchema) {
        this.StorageSchema = StorageSchema;
    }

    /**
     * Get Result set Table name 
     * @return StorageTable Result set Table name
     */
    public String getStorageTable() {
        return this.StorageTable;
    }

    /**
     * Set Result set Table name
     * @param StorageTable Result set Table name
     */
    public void setStorageTable(String StorageTable) {
        this.StorageTable = StorageTable;
    }

    /**
     * Get Selected columns 
     * @return SelectedLabels Selected columns
     */
    public Label [] getSelectedLabels() {
        return this.SelectedLabels;
    }

    /**
     * Set Selected columns
     * @param SelectedLabels Selected columns
     */
    public void setSelectedLabels(Label [] SelectedLabels) {
        this.SelectedLabels = SelectedLabels;
    }

    /**
     * Get Feature lookup configuration 
     * @return FeatureLookup Feature lookup configuration
     */
    public FeatureLookup [] getFeatureLookup() {
        return this.FeatureLookup;
    }

    /**
     * Set Feature lookup configuration
     * @param FeatureLookup Feature lookup configuration
     */
    public void setFeatureLookup(FeatureLookup [] FeatureLookup) {
        this.FeatureLookup = FeatureLookup;
    }

    public TrainingData() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TrainingData(TrainingData source) {
        if (source.Catalog != null) {
            this.Catalog = new String(source.Catalog);
        }
        if (source.Schema != null) {
            this.Schema = new String(source.Schema);
        }
        if (source.Table != null) {
            this.Table = new String(source.Table);
        }
        if (source.TargetLabel != null) {
            this.TargetLabel = new Label(source.TargetLabel);
        }
        if (source.DiscardedLabels != null) {
            this.DiscardedLabels = new Label[source.DiscardedLabels.length];
            for (int i = 0; i < source.DiscardedLabels.length; i++) {
                this.DiscardedLabels[i] = new Label(source.DiscardedLabels[i]);
            }
        }
        if (source.PredictionLabel != null) {
            this.PredictionLabel = new Label(source.PredictionLabel);
        }
        if (source.EvaluationInterval != null) {
            this.EvaluationInterval = new String(source.EvaluationInterval);
        }
        if (source.ForecastHorizon != null) {
            this.ForecastHorizon = new Long(source.ForecastHorizon);
        }
        if (source.StorageCatalog != null) {
            this.StorageCatalog = new String(source.StorageCatalog);
        }
        if (source.StorageSchema != null) {
            this.StorageSchema = new String(source.StorageSchema);
        }
        if (source.StorageTable != null) {
            this.StorageTable = new String(source.StorageTable);
        }
        if (source.SelectedLabels != null) {
            this.SelectedLabels = new Label[source.SelectedLabels.length];
            for (int i = 0; i < source.SelectedLabels.length; i++) {
                this.SelectedLabels[i] = new Label(source.SelectedLabels[i]);
            }
        }
        if (source.FeatureLookup != null) {
            this.FeatureLookup = new FeatureLookup[source.FeatureLookup.length];
            for (int i = 0; i < source.FeatureLookup.length; i++) {
                this.FeatureLookup[i] = new FeatureLookup(source.FeatureLookup[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Catalog", this.Catalog);
        this.setParamSimple(map, prefix + "Schema", this.Schema);
        this.setParamSimple(map, prefix + "Table", this.Table);
        this.setParamObj(map, prefix + "TargetLabel.", this.TargetLabel);
        this.setParamArrayObj(map, prefix + "DiscardedLabels.", this.DiscardedLabels);
        this.setParamObj(map, prefix + "PredictionLabel.", this.PredictionLabel);
        this.setParamSimple(map, prefix + "EvaluationInterval", this.EvaluationInterval);
        this.setParamSimple(map, prefix + "ForecastHorizon", this.ForecastHorizon);
        this.setParamSimple(map, prefix + "StorageCatalog", this.StorageCatalog);
        this.setParamSimple(map, prefix + "StorageSchema", this.StorageSchema);
        this.setParamSimple(map, prefix + "StorageTable", this.StorageTable);
        this.setParamArrayObj(map, prefix + "SelectedLabels.", this.SelectedLabels);
        this.setParamArrayObj(map, prefix + "FeatureLookup.", this.FeatureLookup);

    }
}

