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

public class ModelChargingItem extends AbstractModel {

    /**
    * <p>Price dimension flag. Values: Input, Output, Cache, Thinking, BatchInput, BatchOutput, BatchCache, ImageInput, ImageOutput, Search.</p>
    */
    @SerializedName("PriceName")
    @Expose
    private String PriceName;

    /**
    * 
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>Price value.</p>
    */
    @SerializedName("Price")
    @Expose
    private String Price;

    /**
    * <p>Price unit. The backend directly provides text in the current language (for example, CNY/million tokens, CNY/image, points/time).</p>
    */
    @SerializedName("PriceUnit")
    @Expose
    private String PriceUnit;

    /**
    * <p>Peak price. Being empty indicates no peak pricing</p>
    */
    @SerializedName("PeakPrice")
    @Expose
    private String PeakPrice;

    /**
    * <p>Specifications description. For example, vision/speech models have values (such as with reference video 540P, image-to-video first frame 720P, action control 1080P, audio - unspecified timbre). Other models are empty.</p>
    */
    @SerializedName("Specification")
    @Expose
    private String Specification;

    /**
    * <p>Token amount description. For example, vision/speech models have a value (such as 62,500 Tokens for the first second, and 15,625 Tokens per second subsequently), while other models are empty.</p>
    */
    @SerializedName("Usage")
    @Expose
    private String Usage;

    /**
    * <p>Reference/estimated charge description. For example, vision/speech models have values (such as 0.625 CNY for the first second, 0.15625 CNY for each subsequent second). Other models are empty.</p>
    */
    @SerializedName("ReferencePrice")
    @Expose
    private String ReferencePrice;

    /**
     * Get <p>Price dimension flag. Values: Input, Output, Cache, Thinking, BatchInput, BatchOutput, BatchCache, ImageInput, ImageOutput, Search.</p> 
     * @return PriceName <p>Price dimension flag. Values: Input, Output, Cache, Thinking, BatchInput, BatchOutput, BatchCache, ImageInput, ImageOutput, Search.</p>
     */
    public String getPriceName() {
        return this.PriceName;
    }

    /**
     * Set <p>Price dimension flag. Values: Input, Output, Cache, Thinking, BatchInput, BatchOutput, BatchCache, ImageInput, ImageOutput, Search.</p>
     * @param PriceName <p>Price dimension flag. Values: Input, Output, Cache, Thinking, BatchInput, BatchOutput, BatchCache, ImageInput, ImageOutput, Search.</p>
     */
    public void setPriceName(String PriceName) {
        this.PriceName = PriceName;
    }

    /**
     * Get  
     * @return DisplayName 
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set 
     * @param DisplayName 
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>Price value.</p> 
     * @return Price <p>Price value.</p>
     */
    public String getPrice() {
        return this.Price;
    }

    /**
     * Set <p>Price value.</p>
     * @param Price <p>Price value.</p>
     */
    public void setPrice(String Price) {
        this.Price = Price;
    }

    /**
     * Get <p>Price unit. The backend directly provides text in the current language (for example, CNY/million tokens, CNY/image, points/time).</p> 
     * @return PriceUnit <p>Price unit. The backend directly provides text in the current language (for example, CNY/million tokens, CNY/image, points/time).</p>
     */
    public String getPriceUnit() {
        return this.PriceUnit;
    }

    /**
     * Set <p>Price unit. The backend directly provides text in the current language (for example, CNY/million tokens, CNY/image, points/time).</p>
     * @param PriceUnit <p>Price unit. The backend directly provides text in the current language (for example, CNY/million tokens, CNY/image, points/time).</p>
     */
    public void setPriceUnit(String PriceUnit) {
        this.PriceUnit = PriceUnit;
    }

    /**
     * Get <p>Peak price. Being empty indicates no peak pricing</p> 
     * @return PeakPrice <p>Peak price. Being empty indicates no peak pricing</p>
     */
    public String getPeakPrice() {
        return this.PeakPrice;
    }

    /**
     * Set <p>Peak price. Being empty indicates no peak pricing</p>
     * @param PeakPrice <p>Peak price. Being empty indicates no peak pricing</p>
     */
    public void setPeakPrice(String PeakPrice) {
        this.PeakPrice = PeakPrice;
    }

    /**
     * Get <p>Specifications description. For example, vision/speech models have values (such as with reference video 540P, image-to-video first frame 720P, action control 1080P, audio - unspecified timbre). Other models are empty.</p> 
     * @return Specification <p>Specifications description. For example, vision/speech models have values (such as with reference video 540P, image-to-video first frame 720P, action control 1080P, audio - unspecified timbre). Other models are empty.</p>
     */
    public String getSpecification() {
        return this.Specification;
    }

    /**
     * Set <p>Specifications description. For example, vision/speech models have values (such as with reference video 540P, image-to-video first frame 720P, action control 1080P, audio - unspecified timbre). Other models are empty.</p>
     * @param Specification <p>Specifications description. For example, vision/speech models have values (such as with reference video 540P, image-to-video first frame 720P, action control 1080P, audio - unspecified timbre). Other models are empty.</p>
     */
    public void setSpecification(String Specification) {
        this.Specification = Specification;
    }

    /**
     * Get <p>Token amount description. For example, vision/speech models have a value (such as 62,500 Tokens for the first second, and 15,625 Tokens per second subsequently), while other models are empty.</p> 
     * @return Usage <p>Token amount description. For example, vision/speech models have a value (such as 62,500 Tokens for the first second, and 15,625 Tokens per second subsequently), while other models are empty.</p>
     */
    public String getUsage() {
        return this.Usage;
    }

    /**
     * Set <p>Token amount description. For example, vision/speech models have a value (such as 62,500 Tokens for the first second, and 15,625 Tokens per second subsequently), while other models are empty.</p>
     * @param Usage <p>Token amount description. For example, vision/speech models have a value (such as 62,500 Tokens for the first second, and 15,625 Tokens per second subsequently), while other models are empty.</p>
     */
    public void setUsage(String Usage) {
        this.Usage = Usage;
    }

    /**
     * Get <p>Reference/estimated charge description. For example, vision/speech models have values (such as 0.625 CNY for the first second, 0.15625 CNY for each subsequent second). Other models are empty.</p> 
     * @return ReferencePrice <p>Reference/estimated charge description. For example, vision/speech models have values (such as 0.625 CNY for the first second, 0.15625 CNY for each subsequent second). Other models are empty.</p>
     */
    public String getReferencePrice() {
        return this.ReferencePrice;
    }

    /**
     * Set <p>Reference/estimated charge description. For example, vision/speech models have values (such as 0.625 CNY for the first second, 0.15625 CNY for each subsequent second). Other models are empty.</p>
     * @param ReferencePrice <p>Reference/estimated charge description. For example, vision/speech models have values (such as 0.625 CNY for the first second, 0.15625 CNY for each subsequent second). Other models are empty.</p>
     */
    public void setReferencePrice(String ReferencePrice) {
        this.ReferencePrice = ReferencePrice;
    }

    public ModelChargingItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelChargingItem(ModelChargingItem source) {
        if (source.PriceName != null) {
            this.PriceName = new String(source.PriceName);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.Price != null) {
            this.Price = new String(source.Price);
        }
        if (source.PriceUnit != null) {
            this.PriceUnit = new String(source.PriceUnit);
        }
        if (source.PeakPrice != null) {
            this.PeakPrice = new String(source.PeakPrice);
        }
        if (source.Specification != null) {
            this.Specification = new String(source.Specification);
        }
        if (source.Usage != null) {
            this.Usage = new String(source.Usage);
        }
        if (source.ReferencePrice != null) {
            this.ReferencePrice = new String(source.ReferencePrice);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PriceName", this.PriceName);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "Price", this.Price);
        this.setParamSimple(map, prefix + "PriceUnit", this.PriceUnit);
        this.setParamSimple(map, prefix + "PeakPrice", this.PeakPrice);
        this.setParamSimple(map, prefix + "Specification", this.Specification);
        this.setParamSimple(map, prefix + "Usage", this.Usage);
        this.setParamSimple(map, prefix + "ReferencePrice", this.ReferencePrice);

    }
}

