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

public class URLNormalizationParameters extends AbstractModel {

    /**
    * <p>Indicates whether to enable URL normalization.</p><p>Valid values:</p><ul><li>on: Enables URL normalization.</li><li>off: Disables URL normalization.</li></ul><p>After it is enabled, client requests are normalized according to RFC-3986 when they arrive at the edge node. The rule engine, cache purge and prefetch, and security protection are all based on the normalized URL. It takes effect for both client access and origin-pull requests. Token authentication calculation still uses the URL before normalization. When the value of Switch is on, you need to set the URL normalization behavior (whether to enable converting backslashes to forward slashes ConvertBackslashesToForwardSlashes, whether to enable merging consecutive forward slashes CollapseConsecutiveSlashes, and whether to enable percent-encoding request parameters PercentEncodeRequestParams).</p>
    */
    @SerializedName("Switch")
    @Expose
    private String Switch;

    /**
    * <p>Indicates whether to convert backslashes to forward slashes.</p><p>Valid values:</p><ul><li>on: Converts backslashes to forward slashes.</li><li>off: Does not convert backslashes to forward slashes.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable converting backslashes to forward slashes, you need to enable URL normalization, that is, set Switch to on.</p>
    */
    @SerializedName("ConvertBackslashesToForwardSlashes")
    @Expose
    private String ConvertBackslashesToForwardSlashes;

    /**
    * <p>Indicates whether to merge consecutive forward slashes.</p><p>Valid values:</p><ul><li>on: Merges consecutive forward slashes.</li><li>off: Does not merge consecutive forward slashes.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable merging consecutive forward slashes, you need to enable URL normalization, that is, set Switch to on.</p>
    */
    @SerializedName("CollapseConsecutiveSlashes")
    @Expose
    private String CollapseConsecutiveSlashes;

    /**
    * <p>Indicates whether to enable percent-encoding for request parameters.</p><p>Valid values:</p><ul><li>on: Enables percent-encoding for request parameters.</li><li>off: Does not enable percent-encoding for request parameters.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable percent-encoding for request parameters, you need to enable URL normalization, that is, set Switch to on.</p>
    */
    @SerializedName("PercentEncodeRequestParams")
    @Expose
    private String PercentEncodeRequestParams;

    /**
     * Get <p>Indicates whether to enable URL normalization.</p><p>Valid values:</p><ul><li>on: Enables URL normalization.</li><li>off: Disables URL normalization.</li></ul><p>After it is enabled, client requests are normalized according to RFC-3986 when they arrive at the edge node. The rule engine, cache purge and prefetch, and security protection are all based on the normalized URL. It takes effect for both client access and origin-pull requests. Token authentication calculation still uses the URL before normalization. When the value of Switch is on, you need to set the URL normalization behavior (whether to enable converting backslashes to forward slashes ConvertBackslashesToForwardSlashes, whether to enable merging consecutive forward slashes CollapseConsecutiveSlashes, and whether to enable percent-encoding request parameters PercentEncodeRequestParams).</p> 
     * @return Switch <p>Indicates whether to enable URL normalization.</p><p>Valid values:</p><ul><li>on: Enables URL normalization.</li><li>off: Disables URL normalization.</li></ul><p>After it is enabled, client requests are normalized according to RFC-3986 when they arrive at the edge node. The rule engine, cache purge and prefetch, and security protection are all based on the normalized URL. It takes effect for both client access and origin-pull requests. Token authentication calculation still uses the URL before normalization. When the value of Switch is on, you need to set the URL normalization behavior (whether to enable converting backslashes to forward slashes ConvertBackslashesToForwardSlashes, whether to enable merging consecutive forward slashes CollapseConsecutiveSlashes, and whether to enable percent-encoding request parameters PercentEncodeRequestParams).</p>
     */
    public String getSwitch() {
        return this.Switch;
    }

    /**
     * Set <p>Indicates whether to enable URL normalization.</p><p>Valid values:</p><ul><li>on: Enables URL normalization.</li><li>off: Disables URL normalization.</li></ul><p>After it is enabled, client requests are normalized according to RFC-3986 when they arrive at the edge node. The rule engine, cache purge and prefetch, and security protection are all based on the normalized URL. It takes effect for both client access and origin-pull requests. Token authentication calculation still uses the URL before normalization. When the value of Switch is on, you need to set the URL normalization behavior (whether to enable converting backslashes to forward slashes ConvertBackslashesToForwardSlashes, whether to enable merging consecutive forward slashes CollapseConsecutiveSlashes, and whether to enable percent-encoding request parameters PercentEncodeRequestParams).</p>
     * @param Switch <p>Indicates whether to enable URL normalization.</p><p>Valid values:</p><ul><li>on: Enables URL normalization.</li><li>off: Disables URL normalization.</li></ul><p>After it is enabled, client requests are normalized according to RFC-3986 when they arrive at the edge node. The rule engine, cache purge and prefetch, and security protection are all based on the normalized URL. It takes effect for both client access and origin-pull requests. Token authentication calculation still uses the URL before normalization. When the value of Switch is on, you need to set the URL normalization behavior (whether to enable converting backslashes to forward slashes ConvertBackslashesToForwardSlashes, whether to enable merging consecutive forward slashes CollapseConsecutiveSlashes, and whether to enable percent-encoding request parameters PercentEncodeRequestParams).</p>
     */
    public void setSwitch(String Switch) {
        this.Switch = Switch;
    }

    /**
     * Get <p>Indicates whether to convert backslashes to forward slashes.</p><p>Valid values:</p><ul><li>on: Converts backslashes to forward slashes.</li><li>off: Does not convert backslashes to forward slashes.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable converting backslashes to forward slashes, you need to enable URL normalization, that is, set Switch to on.</p> 
     * @return ConvertBackslashesToForwardSlashes <p>Indicates whether to convert backslashes to forward slashes.</p><p>Valid values:</p><ul><li>on: Converts backslashes to forward slashes.</li><li>off: Does not convert backslashes to forward slashes.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable converting backslashes to forward slashes, you need to enable URL normalization, that is, set Switch to on.</p>
     */
    public String getConvertBackslashesToForwardSlashes() {
        return this.ConvertBackslashesToForwardSlashes;
    }

    /**
     * Set <p>Indicates whether to convert backslashes to forward slashes.</p><p>Valid values:</p><ul><li>on: Converts backslashes to forward slashes.</li><li>off: Does not convert backslashes to forward slashes.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable converting backslashes to forward slashes, you need to enable URL normalization, that is, set Switch to on.</p>
     * @param ConvertBackslashesToForwardSlashes <p>Indicates whether to convert backslashes to forward slashes.</p><p>Valid values:</p><ul><li>on: Converts backslashes to forward slashes.</li><li>off: Does not convert backslashes to forward slashes.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable converting backslashes to forward slashes, you need to enable URL normalization, that is, set Switch to on.</p>
     */
    public void setConvertBackslashesToForwardSlashes(String ConvertBackslashesToForwardSlashes) {
        this.ConvertBackslashesToForwardSlashes = ConvertBackslashesToForwardSlashes;
    }

    /**
     * Get <p>Indicates whether to merge consecutive forward slashes.</p><p>Valid values:</p><ul><li>on: Merges consecutive forward slashes.</li><li>off: Does not merge consecutive forward slashes.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable merging consecutive forward slashes, you need to enable URL normalization, that is, set Switch to on.</p> 
     * @return CollapseConsecutiveSlashes <p>Indicates whether to merge consecutive forward slashes.</p><p>Valid values:</p><ul><li>on: Merges consecutive forward slashes.</li><li>off: Does not merge consecutive forward slashes.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable merging consecutive forward slashes, you need to enable URL normalization, that is, set Switch to on.</p>
     */
    public String getCollapseConsecutiveSlashes() {
        return this.CollapseConsecutiveSlashes;
    }

    /**
     * Set <p>Indicates whether to merge consecutive forward slashes.</p><p>Valid values:</p><ul><li>on: Merges consecutive forward slashes.</li><li>off: Does not merge consecutive forward slashes.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable merging consecutive forward slashes, you need to enable URL normalization, that is, set Switch to on.</p>
     * @param CollapseConsecutiveSlashes <p>Indicates whether to merge consecutive forward slashes.</p><p>Valid values:</p><ul><li>on: Merges consecutive forward slashes.</li><li>off: Does not merge consecutive forward slashes.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable merging consecutive forward slashes, you need to enable URL normalization, that is, set Switch to on.</p>
     */
    public void setCollapseConsecutiveSlashes(String CollapseConsecutiveSlashes) {
        this.CollapseConsecutiveSlashes = CollapseConsecutiveSlashes;
    }

    /**
     * Get <p>Indicates whether to enable percent-encoding for request parameters.</p><p>Valid values:</p><ul><li>on: Enables percent-encoding for request parameters.</li><li>off: Does not enable percent-encoding for request parameters.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable percent-encoding for request parameters, you need to enable URL normalization, that is, set Switch to on.</p> 
     * @return PercentEncodeRequestParams <p>Indicates whether to enable percent-encoding for request parameters.</p><p>Valid values:</p><ul><li>on: Enables percent-encoding for request parameters.</li><li>off: Does not enable percent-encoding for request parameters.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable percent-encoding for request parameters, you need to enable URL normalization, that is, set Switch to on.</p>
     */
    public String getPercentEncodeRequestParams() {
        return this.PercentEncodeRequestParams;
    }

    /**
     * Set <p>Indicates whether to enable percent-encoding for request parameters.</p><p>Valid values:</p><ul><li>on: Enables percent-encoding for request parameters.</li><li>off: Does not enable percent-encoding for request parameters.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable percent-encoding for request parameters, you need to enable URL normalization, that is, set Switch to on.</p>
     * @param PercentEncodeRequestParams <p>Indicates whether to enable percent-encoding for request parameters.</p><p>Valid values:</p><ul><li>on: Enables percent-encoding for request parameters.</li><li>off: Does not enable percent-encoding for request parameters.</li></ul><p>Default value: off</p><p>This field is a URL normalization behavior. To enable percent-encoding for request parameters, you need to enable URL normalization, that is, set Switch to on.</p>
     */
    public void setPercentEncodeRequestParams(String PercentEncodeRequestParams) {
        this.PercentEncodeRequestParams = PercentEncodeRequestParams;
    }

    public URLNormalizationParameters() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public URLNormalizationParameters(URLNormalizationParameters source) {
        if (source.Switch != null) {
            this.Switch = new String(source.Switch);
        }
        if (source.ConvertBackslashesToForwardSlashes != null) {
            this.ConvertBackslashesToForwardSlashes = new String(source.ConvertBackslashesToForwardSlashes);
        }
        if (source.CollapseConsecutiveSlashes != null) {
            this.CollapseConsecutiveSlashes = new String(source.CollapseConsecutiveSlashes);
        }
        if (source.PercentEncodeRequestParams != null) {
            this.PercentEncodeRequestParams = new String(source.PercentEncodeRequestParams);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Switch", this.Switch);
        this.setParamSimple(map, prefix + "ConvertBackslashesToForwardSlashes", this.ConvertBackslashesToForwardSlashes);
        this.setParamSimple(map, prefix + "CollapseConsecutiveSlashes", this.CollapseConsecutiveSlashes);
        this.setParamSimple(map, prefix + "PercentEncodeRequestParams", this.PercentEncodeRequestParams);

    }
}

