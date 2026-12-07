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

public class VideoDepthEstimationRequest extends AbstractModel {

    /**
    * <p><b>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. For customers who activate VOD on or after December 25, 2023, this field must be set to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</b></p>
    */
    @SerializedName("SubAppId")
    @Expose
    private Long SubAppId;

    /**
    * Input video URL. Required. Three forms are supported and automatically identified by prefix:
vod://{FileId} — References a VOD media asset under the current account. The media asset must exist and not be in a disabled state; otherwise, a parameter error will be reported. The source file is not affected.
http(s)://... — A publicly downloadable video URL, with a maximum length of 8182 characters.
data:{mime};base64,{payload} — Base64 inline media, suitable for small-sized materials. The maximum size after decoding is 20 MB, and the mime must be a video container type (such as video/mp4 or video/quicktime).
    */
    @SerializedName("Url")
    @Expose
    private String Url;

    /**
    * Output storage configuration. If not specified, temporary storage is used.
    */
    @SerializedName("OutputConfig")
    @Expose
    private VideoDepthEstimationOutputConfig OutputConfig;

    /**
    * Deduplication identifier. If a request with the same identifier was made within the last three days, the current request will return an error. The maximum length is 50 characters. If this parameter is not specified or is an empty string, no deduplication is performed.
    */
    @SerializedName("SessionId")
    @Expose
    private String SessionId;

    /**
    * Source context, used to pass through user request information. The task completion callback will return the value of this field. The maximum length is 1000 characters.
    */
    @SerializedName("SessionContext")
    @Expose
    private String SessionContext;

    /**
    * Task priority. A larger value indicates a higher priority. The value range is -10 to 10. If not specified, the default value is 0.
    */
    @SerializedName("TasksPriority")
    @Expose
    private Long TasksPriority;

    /**
    * Reserved field for special use.
    */
    @SerializedName("ExtInfo")
    @Expose
    private String ExtInfo;

    /**
     * Get <p><b>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. For customers who activate VOD on or after December 25, 2023, this field must be set to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</b></p> 
     * @return SubAppId <p><b>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. For customers who activate VOD on or after December 25, 2023, this field must be set to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</b></p>
     */
    public Long getSubAppId() {
        return this.SubAppId;
    }

    /**
     * Set <p><b>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. For customers who activate VOD on or after December 25, 2023, this field must be set to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</b></p>
     * @param SubAppId <p><b>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. For customers who activate VOD on or after December 25, 2023, this field must be set to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</b></p>
     */
    public void setSubAppId(Long SubAppId) {
        this.SubAppId = SubAppId;
    }

    /**
     * Get Input video URL. Required. Three forms are supported and automatically identified by prefix:
vod://{FileId} — References a VOD media asset under the current account. The media asset must exist and not be in a disabled state; otherwise, a parameter error will be reported. The source file is not affected.
http(s)://... — A publicly downloadable video URL, with a maximum length of 8182 characters.
data:{mime};base64,{payload} — Base64 inline media, suitable for small-sized materials. The maximum size after decoding is 20 MB, and the mime must be a video container type (such as video/mp4 or video/quicktime). 
     * @return Url Input video URL. Required. Three forms are supported and automatically identified by prefix:
vod://{FileId} — References a VOD media asset under the current account. The media asset must exist and not be in a disabled state; otherwise, a parameter error will be reported. The source file is not affected.
http(s)://... — A publicly downloadable video URL, with a maximum length of 8182 characters.
data:{mime};base64,{payload} — Base64 inline media, suitable for small-sized materials. The maximum size after decoding is 20 MB, and the mime must be a video container type (such as video/mp4 or video/quicktime).
     */
    public String getUrl() {
        return this.Url;
    }

    /**
     * Set Input video URL. Required. Three forms are supported and automatically identified by prefix:
vod://{FileId} — References a VOD media asset under the current account. The media asset must exist and not be in a disabled state; otherwise, a parameter error will be reported. The source file is not affected.
http(s)://... — A publicly downloadable video URL, with a maximum length of 8182 characters.
data:{mime};base64,{payload} — Base64 inline media, suitable for small-sized materials. The maximum size after decoding is 20 MB, and the mime must be a video container type (such as video/mp4 or video/quicktime).
     * @param Url Input video URL. Required. Three forms are supported and automatically identified by prefix:
vod://{FileId} — References a VOD media asset under the current account. The media asset must exist and not be in a disabled state; otherwise, a parameter error will be reported. The source file is not affected.
http(s)://... — A publicly downloadable video URL, with a maximum length of 8182 characters.
data:{mime};base64,{payload} — Base64 inline media, suitable for small-sized materials. The maximum size after decoding is 20 MB, and the mime must be a video container type (such as video/mp4 or video/quicktime).
     */
    public void setUrl(String Url) {
        this.Url = Url;
    }

    /**
     * Get Output storage configuration. If not specified, temporary storage is used. 
     * @return OutputConfig Output storage configuration. If not specified, temporary storage is used.
     */
    public VideoDepthEstimationOutputConfig getOutputConfig() {
        return this.OutputConfig;
    }

    /**
     * Set Output storage configuration. If not specified, temporary storage is used.
     * @param OutputConfig Output storage configuration. If not specified, temporary storage is used.
     */
    public void setOutputConfig(VideoDepthEstimationOutputConfig OutputConfig) {
        this.OutputConfig = OutputConfig;
    }

    /**
     * Get Deduplication identifier. If a request with the same identifier was made within the last three days, the current request will return an error. The maximum length is 50 characters. If this parameter is not specified or is an empty string, no deduplication is performed. 
     * @return SessionId Deduplication identifier. If a request with the same identifier was made within the last three days, the current request will return an error. The maximum length is 50 characters. If this parameter is not specified or is an empty string, no deduplication is performed.
     */
    public String getSessionId() {
        return this.SessionId;
    }

    /**
     * Set Deduplication identifier. If a request with the same identifier was made within the last three days, the current request will return an error. The maximum length is 50 characters. If this parameter is not specified or is an empty string, no deduplication is performed.
     * @param SessionId Deduplication identifier. If a request with the same identifier was made within the last three days, the current request will return an error. The maximum length is 50 characters. If this parameter is not specified or is an empty string, no deduplication is performed.
     */
    public void setSessionId(String SessionId) {
        this.SessionId = SessionId;
    }

    /**
     * Get Source context, used to pass through user request information. The task completion callback will return the value of this field. The maximum length is 1000 characters. 
     * @return SessionContext Source context, used to pass through user request information. The task completion callback will return the value of this field. The maximum length is 1000 characters.
     */
    public String getSessionContext() {
        return this.SessionContext;
    }

    /**
     * Set Source context, used to pass through user request information. The task completion callback will return the value of this field. The maximum length is 1000 characters.
     * @param SessionContext Source context, used to pass through user request information. The task completion callback will return the value of this field. The maximum length is 1000 characters.
     */
    public void setSessionContext(String SessionContext) {
        this.SessionContext = SessionContext;
    }

    /**
     * Get Task priority. A larger value indicates a higher priority. The value range is -10 to 10. If not specified, the default value is 0. 
     * @return TasksPriority Task priority. A larger value indicates a higher priority. The value range is -10 to 10. If not specified, the default value is 0.
     */
    public Long getTasksPriority() {
        return this.TasksPriority;
    }

    /**
     * Set Task priority. A larger value indicates a higher priority. The value range is -10 to 10. If not specified, the default value is 0.
     * @param TasksPriority Task priority. A larger value indicates a higher priority. The value range is -10 to 10. If not specified, the default value is 0.
     */
    public void setTasksPriority(Long TasksPriority) {
        this.TasksPriority = TasksPriority;
    }

    /**
     * Get Reserved field for special use. 
     * @return ExtInfo Reserved field for special use.
     */
    public String getExtInfo() {
        return this.ExtInfo;
    }

    /**
     * Set Reserved field for special use.
     * @param ExtInfo Reserved field for special use.
     */
    public void setExtInfo(String ExtInfo) {
        this.ExtInfo = ExtInfo;
    }

    public VideoDepthEstimationRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VideoDepthEstimationRequest(VideoDepthEstimationRequest source) {
        if (source.SubAppId != null) {
            this.SubAppId = new Long(source.SubAppId);
        }
        if (source.Url != null) {
            this.Url = new String(source.Url);
        }
        if (source.OutputConfig != null) {
            this.OutputConfig = new VideoDepthEstimationOutputConfig(source.OutputConfig);
        }
        if (source.SessionId != null) {
            this.SessionId = new String(source.SessionId);
        }
        if (source.SessionContext != null) {
            this.SessionContext = new String(source.SessionContext);
        }
        if (source.TasksPriority != null) {
            this.TasksPriority = new Long(source.TasksPriority);
        }
        if (source.ExtInfo != null) {
            this.ExtInfo = new String(source.ExtInfo);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SubAppId", this.SubAppId);
        this.setParamSimple(map, prefix + "Url", this.Url);
        this.setParamObj(map, prefix + "OutputConfig.", this.OutputConfig);
        this.setParamSimple(map, prefix + "SessionId", this.SessionId);
        this.setParamSimple(map, prefix + "SessionContext", this.SessionContext);
        this.setParamSimple(map, prefix + "TasksPriority", this.TasksPriority);
        this.setParamSimple(map, prefix + "ExtInfo", this.ExtInfo);

    }
}

