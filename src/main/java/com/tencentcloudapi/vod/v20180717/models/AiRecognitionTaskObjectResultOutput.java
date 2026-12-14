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
package com.tencentcloudapi.vod.v20180717.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AiRecognitionTaskObjectResultOutput extends AbstractModel {

    /**
    * Result set of intelligent object recognition.
<font color=red>Note</font>: This list displays only the first 100 elements at most. To obtain the complete results, get them from the file corresponding to ResultSetFileUrl.
    */
    @SerializedName("ResultSet")
    @Expose
    private AiRecognitionTaskObjectResultItem [] ResultSet;

    /**
    * URL of the result set file for intelligent object recognition. The file content is in JSON format, and its data structure is consistent with the ResultSet field. (The file is not stored permanently and will be deleted after the ResultSetFileUrlExpireTime is reached.)
    */
    @SerializedName("ResultSetFileUrl")
    @Expose
    private String ResultSetFileUrl;

    /**
    * Expiration time of the URL of the result set file for intelligent object recognition, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
    */
    @SerializedName("ResultSetFileUrlExpireTime")
    @Expose
    private String ResultSetFileUrlExpireTime;

    /**
     * Get Result set of intelligent object recognition.
<font color=red>Note</font>: This list displays only the first 100 elements at most. To obtain the complete results, get them from the file corresponding to ResultSetFileUrl. 
     * @return ResultSet Result set of intelligent object recognition.
<font color=red>Note</font>: This list displays only the first 100 elements at most. To obtain the complete results, get them from the file corresponding to ResultSetFileUrl.
     */
    public AiRecognitionTaskObjectResultItem [] getResultSet() {
        return this.ResultSet;
    }

    /**
     * Set Result set of intelligent object recognition.
<font color=red>Note</font>: This list displays only the first 100 elements at most. To obtain the complete results, get them from the file corresponding to ResultSetFileUrl.
     * @param ResultSet Result set of intelligent object recognition.
<font color=red>Note</font>: This list displays only the first 100 elements at most. To obtain the complete results, get them from the file corresponding to ResultSetFileUrl.
     */
    public void setResultSet(AiRecognitionTaskObjectResultItem [] ResultSet) {
        this.ResultSet = ResultSet;
    }

    /**
     * Get URL of the result set file for intelligent object recognition. The file content is in JSON format, and its data structure is consistent with the ResultSet field. (The file is not stored permanently and will be deleted after the ResultSetFileUrlExpireTime is reached.) 
     * @return ResultSetFileUrl URL of the result set file for intelligent object recognition. The file content is in JSON format, and its data structure is consistent with the ResultSet field. (The file is not stored permanently and will be deleted after the ResultSetFileUrlExpireTime is reached.)
     */
    public String getResultSetFileUrl() {
        return this.ResultSetFileUrl;
    }

    /**
     * Set URL of the result set file for intelligent object recognition. The file content is in JSON format, and its data structure is consistent with the ResultSet field. (The file is not stored permanently and will be deleted after the ResultSetFileUrlExpireTime is reached.)
     * @param ResultSetFileUrl URL of the result set file for intelligent object recognition. The file content is in JSON format, and its data structure is consistent with the ResultSet field. (The file is not stored permanently and will be deleted after the ResultSetFileUrlExpireTime is reached.)
     */
    public void setResultSetFileUrl(String ResultSetFileUrl) {
        this.ResultSetFileUrl = ResultSetFileUrl;
    }

    /**
     * Get Expiration time of the URL of the result set file for intelligent object recognition, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I). 
     * @return ResultSetFileUrlExpireTime Expiration time of the URL of the result set file for intelligent object recognition, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     */
    public String getResultSetFileUrlExpireTime() {
        return this.ResultSetFileUrlExpireTime;
    }

    /**
     * Set Expiration time of the URL of the result set file for intelligent object recognition, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     * @param ResultSetFileUrlExpireTime Expiration time of the URL of the result set file for intelligent object recognition, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     */
    public void setResultSetFileUrlExpireTime(String ResultSetFileUrlExpireTime) {
        this.ResultSetFileUrlExpireTime = ResultSetFileUrlExpireTime;
    }

    public AiRecognitionTaskObjectResultOutput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AiRecognitionTaskObjectResultOutput(AiRecognitionTaskObjectResultOutput source) {
        if (source.ResultSet != null) {
            this.ResultSet = new AiRecognitionTaskObjectResultItem[source.ResultSet.length];
            for (int i = 0; i < source.ResultSet.length; i++) {
                this.ResultSet[i] = new AiRecognitionTaskObjectResultItem(source.ResultSet[i]);
            }
        }
        if (source.ResultSetFileUrl != null) {
            this.ResultSetFileUrl = new String(source.ResultSetFileUrl);
        }
        if (source.ResultSetFileUrlExpireTime != null) {
            this.ResultSetFileUrlExpireTime = new String(source.ResultSetFileUrlExpireTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "ResultSet.", this.ResultSet);
        this.setParamSimple(map, prefix + "ResultSetFileUrl", this.ResultSetFileUrl);
        this.setParamSimple(map, prefix + "ResultSetFileUrlExpireTime", this.ResultSetFileUrlExpireTime);

    }
}

