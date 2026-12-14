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

public class AigcVideoSceneInfo extends AbstractModel {

    /**
    * AI video generation scenario type. Valid values:
- product_showcase: 360-degree product showcase.
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * Product showcase parameters.
    */
    @SerializedName("ProductShowcaseConfig")
    @Expose
    private ProductShowcaseConfig ProductShowcaseConfig;

    /**
    * <p>Character scenario parameter configuration.</p>
    */
    @SerializedName("CharacterSceneConfig")
    @Expose
    private CharacterSceneConfig CharacterSceneConfig;

    /**
     * Get AI video generation scenario type. Valid values:
- product_showcase: 360-degree product showcase. 
     * @return Type AI video generation scenario type. Valid values:
- product_showcase: 360-degree product showcase.
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set AI video generation scenario type. Valid values:
- product_showcase: 360-degree product showcase.
     * @param Type AI video generation scenario type. Valid values:
- product_showcase: 360-degree product showcase.
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get Product showcase parameters. 
     * @return ProductShowcaseConfig Product showcase parameters.
     */
    public ProductShowcaseConfig getProductShowcaseConfig() {
        return this.ProductShowcaseConfig;
    }

    /**
     * Set Product showcase parameters.
     * @param ProductShowcaseConfig Product showcase parameters.
     */
    public void setProductShowcaseConfig(ProductShowcaseConfig ProductShowcaseConfig) {
        this.ProductShowcaseConfig = ProductShowcaseConfig;
    }

    /**
     * Get <p>Character scenario parameter configuration.</p> 
     * @return CharacterSceneConfig <p>Character scenario parameter configuration.</p>
     */
    public CharacterSceneConfig getCharacterSceneConfig() {
        return this.CharacterSceneConfig;
    }

    /**
     * Set <p>Character scenario parameter configuration.</p>
     * @param CharacterSceneConfig <p>Character scenario parameter configuration.</p>
     */
    public void setCharacterSceneConfig(CharacterSceneConfig CharacterSceneConfig) {
        this.CharacterSceneConfig = CharacterSceneConfig;
    }

    public AigcVideoSceneInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AigcVideoSceneInfo(AigcVideoSceneInfo source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.ProductShowcaseConfig != null) {
            this.ProductShowcaseConfig = new ProductShowcaseConfig(source.ProductShowcaseConfig);
        }
        if (source.CharacterSceneConfig != null) {
            this.CharacterSceneConfig = new CharacterSceneConfig(source.CharacterSceneConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamObj(map, prefix + "ProductShowcaseConfig.", this.ProductShowcaseConfig);
        this.setParamObj(map, prefix + "CharacterSceneConfig.", this.CharacterSceneConfig);

    }
}

