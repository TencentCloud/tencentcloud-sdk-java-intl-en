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

public class ExportAIGWCustomGuardrailHitsResult extends AbstractModel {

    /**
    * <p>Actual export format.</p>
    */
    @SerializedName("Format")
    @Expose
    private String Format;

    /**
    * <p>Number of moderation records actually encoded into the exported content, up to 1000.</p>
    */
    @SerializedName("RowCount")
    @Expose
    private Long RowCount;

    /**
    * <p>Whether the export truncation condition of up to 1000 records per export is reached. If true, more records may exist. Narrow the time range and export them separately.</p>
    */
    @SerializedName("Truncated")
    @Expose
    private Boolean Truncated;

    /**
    * <p>Base64-encoded string of the CSV/JSON file content. Decode it with Base64 before saving. It is not a download URL.</p>
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
     * Get <p>Actual export format.</p> 
     * @return Format <p>Actual export format.</p>
     */
    public String getFormat() {
        return this.Format;
    }

    /**
     * Set <p>Actual export format.</p>
     * @param Format <p>Actual export format.</p>
     */
    public void setFormat(String Format) {
        this.Format = Format;
    }

    /**
     * Get <p>Number of moderation records actually encoded into the exported content, up to 1000.</p> 
     * @return RowCount <p>Number of moderation records actually encoded into the exported content, up to 1000.</p>
     */
    public Long getRowCount() {
        return this.RowCount;
    }

    /**
     * Set <p>Number of moderation records actually encoded into the exported content, up to 1000.</p>
     * @param RowCount <p>Number of moderation records actually encoded into the exported content, up to 1000.</p>
     */
    public void setRowCount(Long RowCount) {
        this.RowCount = RowCount;
    }

    /**
     * Get <p>Whether the export truncation condition of up to 1000 records per export is reached. If true, more records may exist. Narrow the time range and export them separately.</p> 
     * @return Truncated <p>Whether the export truncation condition of up to 1000 records per export is reached. If true, more records may exist. Narrow the time range and export them separately.</p>
     */
    public Boolean getTruncated() {
        return this.Truncated;
    }

    /**
     * Set <p>Whether the export truncation condition of up to 1000 records per export is reached. If true, more records may exist. Narrow the time range and export them separately.</p>
     * @param Truncated <p>Whether the export truncation condition of up to 1000 records per export is reached. If true, more records may exist. Narrow the time range and export them separately.</p>
     */
    public void setTruncated(Boolean Truncated) {
        this.Truncated = Truncated;
    }

    /**
     * Get <p>Base64-encoded string of the CSV/JSON file content. Decode it with Base64 before saving. It is not a download URL.</p> 
     * @return Content <p>Base64-encoded string of the CSV/JSON file content. Decode it with Base64 before saving. It is not a download URL.</p>
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>Base64-encoded string of the CSV/JSON file content. Decode it with Base64 before saving. It is not a download URL.</p>
     * @param Content <p>Base64-encoded string of the CSV/JSON file content. Decode it with Base64 before saving. It is not a download URL.</p>
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    public ExportAIGWCustomGuardrailHitsResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExportAIGWCustomGuardrailHitsResult(ExportAIGWCustomGuardrailHitsResult source) {
        if (source.Format != null) {
            this.Format = new String(source.Format);
        }
        if (source.RowCount != null) {
            this.RowCount = new Long(source.RowCount);
        }
        if (source.Truncated != null) {
            this.Truncated = new Boolean(source.Truncated);
        }
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Format", this.Format);
        this.setParamSimple(map, prefix + "RowCount", this.RowCount);
        this.setParamSimple(map, prefix + "Truncated", this.Truncated);
        this.setParamSimple(map, prefix + "Content", this.Content);

    }
}

