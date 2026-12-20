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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LogFormat extends AbstractModel {

    /**
    * <p>Log output format. Valid values:</p><ul><li>json: Use the preset log output format JSON Lines, where fields in a single log are presented as key-value pairs.</li><li>csv: Use the preset log output format csv, where only field values are presented in a single log, without field names.</li><li>template: Use a custom output template, which supports custom layout and concatenation in a single log according to the custom template. This must be used together with the RecordTemplate field.</li></ul>
    */
    @SerializedName("FormatType")
    @Expose
    private String FormatType;

    /**
    * <p>String added before each log shipping batch. Each log shipping batch may contain multiple log records.</p>
    */
    @SerializedName("BatchPrefix")
    @Expose
    private String BatchPrefix;

    /**
    * <p>String appended after each log shipping batch.</p>
    */
    @SerializedName("BatchSuffix")
    @Expose
    private String BatchSuffix;

    /**
    * <p>Log prefix, a string added before each log record.</p>
    */
    @SerializedName("RecordPrefix")
    @Expose
    private String RecordPrefix;

    /**
    * <p>Log suffix, a string appended after each log record.</p>
    */
    @SerializedName("RecordSuffix")
    @Expose
    private String RecordSuffix;

    /**
    * <p>Log delimiter, a string inserted between log records as a separator. Valid values:</p><ul><li>\n: Line break</li><li>\t: Tab</li><li>,: Halfwidth comma</li></ul>
    */
    @SerializedName("RecordDelimiter")
    @Expose
    private String RecordDelimiter;

    /**
    * <p>Log template, the output template for a single log, with a length limit of 4 KB. It takes effect only when FormatType = template. It supports custom layout and concatenation of configured push fields according to the template.</p>
    */
    @SerializedName("RecordTemplate")
    @Expose
    private String RecordTemplate;

    /**
    * <p>Field delimiter, a string inserted between fields within a single log record as a separator. It takes effect only when FormatType = csv. Valid values:<ul><li>\t: Tab</li><li>,: Halfwidth comma</li><li>;: Halfwidth semicolon</li></ul></p>
    */
    @SerializedName("FieldDelimiter")
    @Expose
    private String FieldDelimiter;

    /**
     * Get <p>Log output format. Valid values:</p><ul><li>json: Use the preset log output format JSON Lines, where fields in a single log are presented as key-value pairs.</li><li>csv: Use the preset log output format csv, where only field values are presented in a single log, without field names.</li><li>template: Use a custom output template, which supports custom layout and concatenation in a single log according to the custom template. This must be used together with the RecordTemplate field.</li></ul> 
     * @return FormatType <p>Log output format. Valid values:</p><ul><li>json: Use the preset log output format JSON Lines, where fields in a single log are presented as key-value pairs.</li><li>csv: Use the preset log output format csv, where only field values are presented in a single log, without field names.</li><li>template: Use a custom output template, which supports custom layout and concatenation in a single log according to the custom template. This must be used together with the RecordTemplate field.</li></ul>
     */
    public String getFormatType() {
        return this.FormatType;
    }

    /**
     * Set <p>Log output format. Valid values:</p><ul><li>json: Use the preset log output format JSON Lines, where fields in a single log are presented as key-value pairs.</li><li>csv: Use the preset log output format csv, where only field values are presented in a single log, without field names.</li><li>template: Use a custom output template, which supports custom layout and concatenation in a single log according to the custom template. This must be used together with the RecordTemplate field.</li></ul>
     * @param FormatType <p>Log output format. Valid values:</p><ul><li>json: Use the preset log output format JSON Lines, where fields in a single log are presented as key-value pairs.</li><li>csv: Use the preset log output format csv, where only field values are presented in a single log, without field names.</li><li>template: Use a custom output template, which supports custom layout and concatenation in a single log according to the custom template. This must be used together with the RecordTemplate field.</li></ul>
     */
    public void setFormatType(String FormatType) {
        this.FormatType = FormatType;
    }

    /**
     * Get <p>String added before each log shipping batch. Each log shipping batch may contain multiple log records.</p> 
     * @return BatchPrefix <p>String added before each log shipping batch. Each log shipping batch may contain multiple log records.</p>
     */
    public String getBatchPrefix() {
        return this.BatchPrefix;
    }

    /**
     * Set <p>String added before each log shipping batch. Each log shipping batch may contain multiple log records.</p>
     * @param BatchPrefix <p>String added before each log shipping batch. Each log shipping batch may contain multiple log records.</p>
     */
    public void setBatchPrefix(String BatchPrefix) {
        this.BatchPrefix = BatchPrefix;
    }

    /**
     * Get <p>String appended after each log shipping batch.</p> 
     * @return BatchSuffix <p>String appended after each log shipping batch.</p>
     */
    public String getBatchSuffix() {
        return this.BatchSuffix;
    }

    /**
     * Set <p>String appended after each log shipping batch.</p>
     * @param BatchSuffix <p>String appended after each log shipping batch.</p>
     */
    public void setBatchSuffix(String BatchSuffix) {
        this.BatchSuffix = BatchSuffix;
    }

    /**
     * Get <p>Log prefix, a string added before each log record.</p> 
     * @return RecordPrefix <p>Log prefix, a string added before each log record.</p>
     */
    public String getRecordPrefix() {
        return this.RecordPrefix;
    }

    /**
     * Set <p>Log prefix, a string added before each log record.</p>
     * @param RecordPrefix <p>Log prefix, a string added before each log record.</p>
     */
    public void setRecordPrefix(String RecordPrefix) {
        this.RecordPrefix = RecordPrefix;
    }

    /**
     * Get <p>Log suffix, a string appended after each log record.</p> 
     * @return RecordSuffix <p>Log suffix, a string appended after each log record.</p>
     */
    public String getRecordSuffix() {
        return this.RecordSuffix;
    }

    /**
     * Set <p>Log suffix, a string appended after each log record.</p>
     * @param RecordSuffix <p>Log suffix, a string appended after each log record.</p>
     */
    public void setRecordSuffix(String RecordSuffix) {
        this.RecordSuffix = RecordSuffix;
    }

    /**
     * Get <p>Log delimiter, a string inserted between log records as a separator. Valid values:</p><ul><li>\n: Line break</li><li>\t: Tab</li><li>,: Halfwidth comma</li></ul> 
     * @return RecordDelimiter <p>Log delimiter, a string inserted between log records as a separator. Valid values:</p><ul><li>\n: Line break</li><li>\t: Tab</li><li>,: Halfwidth comma</li></ul>
     */
    public String getRecordDelimiter() {
        return this.RecordDelimiter;
    }

    /**
     * Set <p>Log delimiter, a string inserted between log records as a separator. Valid values:</p><ul><li>\n: Line break</li><li>\t: Tab</li><li>,: Halfwidth comma</li></ul>
     * @param RecordDelimiter <p>Log delimiter, a string inserted between log records as a separator. Valid values:</p><ul><li>\n: Line break</li><li>\t: Tab</li><li>,: Halfwidth comma</li></ul>
     */
    public void setRecordDelimiter(String RecordDelimiter) {
        this.RecordDelimiter = RecordDelimiter;
    }

    /**
     * Get <p>Log template, the output template for a single log, with a length limit of 4 KB. It takes effect only when FormatType = template. It supports custom layout and concatenation of configured push fields according to the template.</p> 
     * @return RecordTemplate <p>Log template, the output template for a single log, with a length limit of 4 KB. It takes effect only when FormatType = template. It supports custom layout and concatenation of configured push fields according to the template.</p>
     */
    public String getRecordTemplate() {
        return this.RecordTemplate;
    }

    /**
     * Set <p>Log template, the output template for a single log, with a length limit of 4 KB. It takes effect only when FormatType = template. It supports custom layout and concatenation of configured push fields according to the template.</p>
     * @param RecordTemplate <p>Log template, the output template for a single log, with a length limit of 4 KB. It takes effect only when FormatType = template. It supports custom layout and concatenation of configured push fields according to the template.</p>
     */
    public void setRecordTemplate(String RecordTemplate) {
        this.RecordTemplate = RecordTemplate;
    }

    /**
     * Get <p>Field delimiter, a string inserted between fields within a single log record as a separator. It takes effect only when FormatType = csv. Valid values:<ul><li>\t: Tab</li><li>,: Halfwidth comma</li><li>;: Halfwidth semicolon</li></ul></p> 
     * @return FieldDelimiter <p>Field delimiter, a string inserted between fields within a single log record as a separator. It takes effect only when FormatType = csv. Valid values:<ul><li>\t: Tab</li><li>,: Halfwidth comma</li><li>;: Halfwidth semicolon</li></ul></p>
     */
    public String getFieldDelimiter() {
        return this.FieldDelimiter;
    }

    /**
     * Set <p>Field delimiter, a string inserted between fields within a single log record as a separator. It takes effect only when FormatType = csv. Valid values:<ul><li>\t: Tab</li><li>,: Halfwidth comma</li><li>;: Halfwidth semicolon</li></ul></p>
     * @param FieldDelimiter <p>Field delimiter, a string inserted between fields within a single log record as a separator. It takes effect only when FormatType = csv. Valid values:<ul><li>\t: Tab</li><li>,: Halfwidth comma</li><li>;: Halfwidth semicolon</li></ul></p>
     */
    public void setFieldDelimiter(String FieldDelimiter) {
        this.FieldDelimiter = FieldDelimiter;
    }

    public LogFormat() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogFormat(LogFormat source) {
        if (source.FormatType != null) {
            this.FormatType = new String(source.FormatType);
        }
        if (source.BatchPrefix != null) {
            this.BatchPrefix = new String(source.BatchPrefix);
        }
        if (source.BatchSuffix != null) {
            this.BatchSuffix = new String(source.BatchSuffix);
        }
        if (source.RecordPrefix != null) {
            this.RecordPrefix = new String(source.RecordPrefix);
        }
        if (source.RecordSuffix != null) {
            this.RecordSuffix = new String(source.RecordSuffix);
        }
        if (source.RecordDelimiter != null) {
            this.RecordDelimiter = new String(source.RecordDelimiter);
        }
        if (source.RecordTemplate != null) {
            this.RecordTemplate = new String(source.RecordTemplate);
        }
        if (source.FieldDelimiter != null) {
            this.FieldDelimiter = new String(source.FieldDelimiter);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FormatType", this.FormatType);
        this.setParamSimple(map, prefix + "BatchPrefix", this.BatchPrefix);
        this.setParamSimple(map, prefix + "BatchSuffix", this.BatchSuffix);
        this.setParamSimple(map, prefix + "RecordPrefix", this.RecordPrefix);
        this.setParamSimple(map, prefix + "RecordSuffix", this.RecordSuffix);
        this.setParamSimple(map, prefix + "RecordDelimiter", this.RecordDelimiter);
        this.setParamSimple(map, prefix + "RecordTemplate", this.RecordTemplate);
        this.setParamSimple(map, prefix + "FieldDelimiter", this.FieldDelimiter);

    }
}

