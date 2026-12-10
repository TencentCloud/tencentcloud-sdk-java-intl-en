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

public class FileArrivalConfig extends AbstractModel {

    /**
    * <p>COS bucket name where the matched file resides</p><p>Example: dlc-sh-store-139153****</p><p>Optional. If specified, it will be ignored.</p>
    */
    @SerializedName("CosBucket")
    @Expose
    private String CosBucket;

    /**
    * <p>COS region where the matched file resides</p><p>Example: ap-shanghai</p><p>Optional. If specified, it will be ignored.</p>
    */
    @SerializedName("CosRegion")
    @Expose
    private String CosRegion;

    /**
    * <p>File storage path</p><p>Example: cosn://dlc-sh-store-139153**** /test/</p>
    */
    @SerializedName("FileStoragePath")
    @Expose
    private String FileStoragePath;

    /**
    * <p>File name matching rule</p><p>Examples:</p><ul><li>Empty: all files in the current listening scope</li><li><code>*.csv: any file name ending with .csv</code></li><li><code>orders_*.csv: file names starting with orders_ and ending with .csv</code></li><li>orders.csv: exact match of orders.csv</li></ul>
    */
    @SerializedName("FileNamePattern")
    @Expose
    private String FileNamePattern;

    /**
    * <p>Whether to include subdirectories</p><p>Default value: false</p><p>Whether to recursively match subdirectories. Default value: false</p>
    */
    @SerializedName("Recursive")
    @Expose
    private Boolean Recursive;

    /**
    * <p>Minimum trigger interval</p><p>Parameter format: number</p><p>Default value: 300</p><p>Unit: second. Default value: 300 seconds (5 minutes). Valid range: 60–86400 seconds (1–1440 minutes). Minimum interval between two triggers. Files that arrive within this interval will not trigger a run until the interval ends.</p>
    */
    @SerializedName("MinTriggerIntervalTime")
    @Expose
    private String MinTriggerIntervalTime;

    /**
    * <p>Batch waiting time</p><p>Parameter format: number</p><p>Default value: 120</p><p>Unit: second. Default value: 120 seconds (2 minutes). Valid range: 60–3600 seconds (1–60 minutes). The run is triggered after this period of time following file arrival. If a new file arrives during the waiting period, the timer restarts.</p>
    */
    @SerializedName("BatchWaitTime")
    @Expose
    private String BatchWaitTime;

    /**
     * Get <p>COS bucket name where the matched file resides</p><p>Example: dlc-sh-store-139153****</p><p>Optional. If specified, it will be ignored.</p> 
     * @return CosBucket <p>COS bucket name where the matched file resides</p><p>Example: dlc-sh-store-139153****</p><p>Optional. If specified, it will be ignored.</p>
     */
    public String getCosBucket() {
        return this.CosBucket;
    }

    /**
     * Set <p>COS bucket name where the matched file resides</p><p>Example: dlc-sh-store-139153****</p><p>Optional. If specified, it will be ignored.</p>
     * @param CosBucket <p>COS bucket name where the matched file resides</p><p>Example: dlc-sh-store-139153****</p><p>Optional. If specified, it will be ignored.</p>
     */
    public void setCosBucket(String CosBucket) {
        this.CosBucket = CosBucket;
    }

    /**
     * Get <p>COS region where the matched file resides</p><p>Example: ap-shanghai</p><p>Optional. If specified, it will be ignored.</p> 
     * @return CosRegion <p>COS region where the matched file resides</p><p>Example: ap-shanghai</p><p>Optional. If specified, it will be ignored.</p>
     */
    public String getCosRegion() {
        return this.CosRegion;
    }

    /**
     * Set <p>COS region where the matched file resides</p><p>Example: ap-shanghai</p><p>Optional. If specified, it will be ignored.</p>
     * @param CosRegion <p>COS region where the matched file resides</p><p>Example: ap-shanghai</p><p>Optional. If specified, it will be ignored.</p>
     */
    public void setCosRegion(String CosRegion) {
        this.CosRegion = CosRegion;
    }

    /**
     * Get <p>File storage path</p><p>Example: cosn://dlc-sh-store-139153**** /test/</p> 
     * @return FileStoragePath <p>File storage path</p><p>Example: cosn://dlc-sh-store-139153**** /test/</p>
     */
    public String getFileStoragePath() {
        return this.FileStoragePath;
    }

    /**
     * Set <p>File storage path</p><p>Example: cosn://dlc-sh-store-139153**** /test/</p>
     * @param FileStoragePath <p>File storage path</p><p>Example: cosn://dlc-sh-store-139153**** /test/</p>
     */
    public void setFileStoragePath(String FileStoragePath) {
        this.FileStoragePath = FileStoragePath;
    }

    /**
     * Get <p>File name matching rule</p><p>Examples:</p><ul><li>Empty: all files in the current listening scope</li><li><code>*.csv: any file name ending with .csv</code></li><li><code>orders_*.csv: file names starting with orders_ and ending with .csv</code></li><li>orders.csv: exact match of orders.csv</li></ul> 
     * @return FileNamePattern <p>File name matching rule</p><p>Examples:</p><ul><li>Empty: all files in the current listening scope</li><li><code>*.csv: any file name ending with .csv</code></li><li><code>orders_*.csv: file names starting with orders_ and ending with .csv</code></li><li>orders.csv: exact match of orders.csv</li></ul>
     */
    public String getFileNamePattern() {
        return this.FileNamePattern;
    }

    /**
     * Set <p>File name matching rule</p><p>Examples:</p><ul><li>Empty: all files in the current listening scope</li><li><code>*.csv: any file name ending with .csv</code></li><li><code>orders_*.csv: file names starting with orders_ and ending with .csv</code></li><li>orders.csv: exact match of orders.csv</li></ul>
     * @param FileNamePattern <p>File name matching rule</p><p>Examples:</p><ul><li>Empty: all files in the current listening scope</li><li><code>*.csv: any file name ending with .csv</code></li><li><code>orders_*.csv: file names starting with orders_ and ending with .csv</code></li><li>orders.csv: exact match of orders.csv</li></ul>
     */
    public void setFileNamePattern(String FileNamePattern) {
        this.FileNamePattern = FileNamePattern;
    }

    /**
     * Get <p>Whether to include subdirectories</p><p>Default value: false</p><p>Whether to recursively match subdirectories. Default value: false</p> 
     * @return Recursive <p>Whether to include subdirectories</p><p>Default value: false</p><p>Whether to recursively match subdirectories. Default value: false</p>
     */
    public Boolean getRecursive() {
        return this.Recursive;
    }

    /**
     * Set <p>Whether to include subdirectories</p><p>Default value: false</p><p>Whether to recursively match subdirectories. Default value: false</p>
     * @param Recursive <p>Whether to include subdirectories</p><p>Default value: false</p><p>Whether to recursively match subdirectories. Default value: false</p>
     */
    public void setRecursive(Boolean Recursive) {
        this.Recursive = Recursive;
    }

    /**
     * Get <p>Minimum trigger interval</p><p>Parameter format: number</p><p>Default value: 300</p><p>Unit: second. Default value: 300 seconds (5 minutes). Valid range: 60–86400 seconds (1–1440 minutes). Minimum interval between two triggers. Files that arrive within this interval will not trigger a run until the interval ends.</p> 
     * @return MinTriggerIntervalTime <p>Minimum trigger interval</p><p>Parameter format: number</p><p>Default value: 300</p><p>Unit: second. Default value: 300 seconds (5 minutes). Valid range: 60–86400 seconds (1–1440 minutes). Minimum interval between two triggers. Files that arrive within this interval will not trigger a run until the interval ends.</p>
     */
    public String getMinTriggerIntervalTime() {
        return this.MinTriggerIntervalTime;
    }

    /**
     * Set <p>Minimum trigger interval</p><p>Parameter format: number</p><p>Default value: 300</p><p>Unit: second. Default value: 300 seconds (5 minutes). Valid range: 60–86400 seconds (1–1440 minutes). Minimum interval between two triggers. Files that arrive within this interval will not trigger a run until the interval ends.</p>
     * @param MinTriggerIntervalTime <p>Minimum trigger interval</p><p>Parameter format: number</p><p>Default value: 300</p><p>Unit: second. Default value: 300 seconds (5 minutes). Valid range: 60–86400 seconds (1–1440 minutes). Minimum interval between two triggers. Files that arrive within this interval will not trigger a run until the interval ends.</p>
     */
    public void setMinTriggerIntervalTime(String MinTriggerIntervalTime) {
        this.MinTriggerIntervalTime = MinTriggerIntervalTime;
    }

    /**
     * Get <p>Batch waiting time</p><p>Parameter format: number</p><p>Default value: 120</p><p>Unit: second. Default value: 120 seconds (2 minutes). Valid range: 60–3600 seconds (1–60 minutes). The run is triggered after this period of time following file arrival. If a new file arrives during the waiting period, the timer restarts.</p> 
     * @return BatchWaitTime <p>Batch waiting time</p><p>Parameter format: number</p><p>Default value: 120</p><p>Unit: second. Default value: 120 seconds (2 minutes). Valid range: 60–3600 seconds (1–60 minutes). The run is triggered after this period of time following file arrival. If a new file arrives during the waiting period, the timer restarts.</p>
     */
    public String getBatchWaitTime() {
        return this.BatchWaitTime;
    }

    /**
     * Set <p>Batch waiting time</p><p>Parameter format: number</p><p>Default value: 120</p><p>Unit: second. Default value: 120 seconds (2 minutes). Valid range: 60–3600 seconds (1–60 minutes). The run is triggered after this period of time following file arrival. If a new file arrives during the waiting period, the timer restarts.</p>
     * @param BatchWaitTime <p>Batch waiting time</p><p>Parameter format: number</p><p>Default value: 120</p><p>Unit: second. Default value: 120 seconds (2 minutes). Valid range: 60–3600 seconds (1–60 minutes). The run is triggered after this period of time following file arrival. If a new file arrives during the waiting period, the timer restarts.</p>
     */
    public void setBatchWaitTime(String BatchWaitTime) {
        this.BatchWaitTime = BatchWaitTime;
    }

    public FileArrivalConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FileArrivalConfig(FileArrivalConfig source) {
        if (source.CosBucket != null) {
            this.CosBucket = new String(source.CosBucket);
        }
        if (source.CosRegion != null) {
            this.CosRegion = new String(source.CosRegion);
        }
        if (source.FileStoragePath != null) {
            this.FileStoragePath = new String(source.FileStoragePath);
        }
        if (source.FileNamePattern != null) {
            this.FileNamePattern = new String(source.FileNamePattern);
        }
        if (source.Recursive != null) {
            this.Recursive = new Boolean(source.Recursive);
        }
        if (source.MinTriggerIntervalTime != null) {
            this.MinTriggerIntervalTime = new String(source.MinTriggerIntervalTime);
        }
        if (source.BatchWaitTime != null) {
            this.BatchWaitTime = new String(source.BatchWaitTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CosBucket", this.CosBucket);
        this.setParamSimple(map, prefix + "CosRegion", this.CosRegion);
        this.setParamSimple(map, prefix + "FileStoragePath", this.FileStoragePath);
        this.setParamSimple(map, prefix + "FileNamePattern", this.FileNamePattern);
        this.setParamSimple(map, prefix + "Recursive", this.Recursive);
        this.setParamSimple(map, prefix + "MinTriggerIntervalTime", this.MinTriggerIntervalTime);
        this.setParamSimple(map, prefix + "BatchWaitTime", this.BatchWaitTime);

    }
}

