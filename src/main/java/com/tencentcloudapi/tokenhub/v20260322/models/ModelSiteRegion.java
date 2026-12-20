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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModelSiteRegion extends AbstractModel {

    /**
    * Site identifier. Values: domestic (domestic site), international (international site).
    */
    @SerializedName("Site")
    @Expose
    private String Site;

    /**
    * List of available regions under this site, following Tencent Cloud standard region codes (for example, ap-guangzhou, ap-beijing, ap-singapore, na-siliconvalley). An empty array means no available regions for this site.
    */
    @SerializedName("Regions")
    @Expose
    private String [] Regions;

    /**
     * Get Site identifier. Values: domestic (domestic site), international (international site). 
     * @return Site Site identifier. Values: domestic (domestic site), international (international site).
     */
    public String getSite() {
        return this.Site;
    }

    /**
     * Set Site identifier. Values: domestic (domestic site), international (international site).
     * @param Site Site identifier. Values: domestic (domestic site), international (international site).
     */
    public void setSite(String Site) {
        this.Site = Site;
    }

    /**
     * Get List of available regions under this site, following Tencent Cloud standard region codes (for example, ap-guangzhou, ap-beijing, ap-singapore, na-siliconvalley). An empty array means no available regions for this site. 
     * @return Regions List of available regions under this site, following Tencent Cloud standard region codes (for example, ap-guangzhou, ap-beijing, ap-singapore, na-siliconvalley). An empty array means no available regions for this site.
     */
    public String [] getRegions() {
        return this.Regions;
    }

    /**
     * Set List of available regions under this site, following Tencent Cloud standard region codes (for example, ap-guangzhou, ap-beijing, ap-singapore, na-siliconvalley). An empty array means no available regions for this site.
     * @param Regions List of available regions under this site, following Tencent Cloud standard region codes (for example, ap-guangzhou, ap-beijing, ap-singapore, na-siliconvalley). An empty array means no available regions for this site.
     */
    public void setRegions(String [] Regions) {
        this.Regions = Regions;
    }

    public ModelSiteRegion() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelSiteRegion(ModelSiteRegion source) {
        if (source.Site != null) {
            this.Site = new String(source.Site);
        }
        if (source.Regions != null) {
            this.Regions = new String[source.Regions.length];
            for (int i = 0; i < source.Regions.length; i++) {
                this.Regions[i] = new String(source.Regions[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Site", this.Site);
        this.setParamArraySimple(map, prefix + "Regions.", this.Regions);

    }
}

