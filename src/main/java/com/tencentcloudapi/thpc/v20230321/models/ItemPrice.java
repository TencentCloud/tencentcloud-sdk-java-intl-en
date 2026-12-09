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
package com.tencentcloudapi.thpc.v20230321.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ItemPrice extends AbstractModel {

    /**
    * Original price of the total prepaid fees, used in prepaid mode, in the unit of CNY.	
    */
    @SerializedName("OriginalPrice")
    @Expose
    private Float OriginalPrice;

    /**
    * Discounted price of the total prepaid fees, used in prepaid mode, in the unit of CNY.	
    */
    @SerializedName("DiscountPrice")
    @Expose
    private Float DiscountPrice;

    /**
    * Discount, such as 20.0 representing 80% off.
    */
    @SerializedName("Discount")
    @Expose
    private Float Discount;

    /**
    * Original price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as UnitPriceSecondStep, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
    */
    @SerializedName("UnitPrice")
    @Expose
    private Float UnitPrice;

    /**
    * Discounted price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as DiscountUnitPriceSecondStep, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
    */
    @SerializedName("DiscountUnitPrice")
    @Expose
    private Float DiscountUnitPrice;

    /**
    * Subsequent billing unit, used in postpaid mode. Valid values:

HOUR: indicates that the billing unit is calculated on an hourly basis. Currently, the scenarios involving this billing unit include: instances billed by hour (POSTPAID_BY_HOUR) and bandwidth billed by hour (BANDWIDTH_POSTPAID_BY_HOUR):
GB: indicates that the billing unit is calculated on a per-GB basis. Currently, the scenario involving this billing unit is: traffic billed by hour (TRAFFIC_POSTPAID_BY_HOUR).
    */
    @SerializedName("ChargeUnit")
    @Expose
    private String ChargeUnit;

    /**
    * Discounted price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as UnitPriceDiscount
float, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
    */
    @SerializedName("UnitPriceDiscount")
    @Expose
    private Float UnitPriceDiscount;

    /**
     * Get Original price of the total prepaid fees, used in prepaid mode, in the unit of CNY.	 
     * @return OriginalPrice Original price of the total prepaid fees, used in prepaid mode, in the unit of CNY.	
     */
    public Float getOriginalPrice() {
        return this.OriginalPrice;
    }

    /**
     * Set Original price of the total prepaid fees, used in prepaid mode, in the unit of CNY.	
     * @param OriginalPrice Original price of the total prepaid fees, used in prepaid mode, in the unit of CNY.	
     */
    public void setOriginalPrice(Float OriginalPrice) {
        this.OriginalPrice = OriginalPrice;
    }

    /**
     * Get Discounted price of the total prepaid fees, used in prepaid mode, in the unit of CNY.	 
     * @return DiscountPrice Discounted price of the total prepaid fees, used in prepaid mode, in the unit of CNY.	
     */
    public Float getDiscountPrice() {
        return this.DiscountPrice;
    }

    /**
     * Set Discounted price of the total prepaid fees, used in prepaid mode, in the unit of CNY.	
     * @param DiscountPrice Discounted price of the total prepaid fees, used in prepaid mode, in the unit of CNY.	
     */
    public void setDiscountPrice(Float DiscountPrice) {
        this.DiscountPrice = DiscountPrice;
    }

    /**
     * Get Discount, such as 20.0 representing 80% off. 
     * @return Discount Discount, such as 20.0 representing 80% off.
     */
    public Float getDiscount() {
        return this.Discount;
    }

    /**
     * Set Discount, such as 20.0 representing 80% off.
     * @param Discount Discount, such as 20.0 representing 80% off.
     */
    public void setDiscount(Float Discount) {
        this.Discount = Discount;
    }

    /**
     * Get Original price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as UnitPriceSecondStep, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours. 
     * @return UnitPrice Original price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as UnitPriceSecondStep, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
     */
    public Float getUnitPrice() {
        return this.UnitPrice;
    }

    /**
     * Set Original price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as UnitPriceSecondStep, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
     * @param UnitPrice Original price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as UnitPriceSecondStep, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
     */
    public void setUnitPrice(Float UnitPrice) {
        this.UnitPrice = UnitPrice;
    }

    /**
     * Get Discounted price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as DiscountUnitPriceSecondStep, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours. 
     * @return DiscountUnitPrice Discounted price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as DiscountUnitPriceSecondStep, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
     */
    public Float getDiscountUnitPrice() {
        return this.DiscountUnitPrice;
    }

    /**
     * Set Discounted price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as DiscountUnitPriceSecondStep, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
     * @param DiscountUnitPrice Discounted price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as DiscountUnitPriceSecondStep, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
     */
    public void setDiscountUnitPrice(Float DiscountUnitPrice) {
        this.DiscountUnitPrice = DiscountUnitPrice;
    }

    /**
     * Get Subsequent billing unit, used in postpaid mode. Valid values:

HOUR: indicates that the billing unit is calculated on an hourly basis. Currently, the scenarios involving this billing unit include: instances billed by hour (POSTPAID_BY_HOUR) and bandwidth billed by hour (BANDWIDTH_POSTPAID_BY_HOUR):
GB: indicates that the billing unit is calculated on a per-GB basis. Currently, the scenario involving this billing unit is: traffic billed by hour (TRAFFIC_POSTPAID_BY_HOUR). 
     * @return ChargeUnit Subsequent billing unit, used in postpaid mode. Valid values:

HOUR: indicates that the billing unit is calculated on an hourly basis. Currently, the scenarios involving this billing unit include: instances billed by hour (POSTPAID_BY_HOUR) and bandwidth billed by hour (BANDWIDTH_POSTPAID_BY_HOUR):
GB: indicates that the billing unit is calculated on a per-GB basis. Currently, the scenario involving this billing unit is: traffic billed by hour (TRAFFIC_POSTPAID_BY_HOUR).
     */
    public String getChargeUnit() {
        return this.ChargeUnit;
    }

    /**
     * Set Subsequent billing unit, used in postpaid mode. Valid values:

HOUR: indicates that the billing unit is calculated on an hourly basis. Currently, the scenarios involving this billing unit include: instances billed by hour (POSTPAID_BY_HOUR) and bandwidth billed by hour (BANDWIDTH_POSTPAID_BY_HOUR):
GB: indicates that the billing unit is calculated on a per-GB basis. Currently, the scenario involving this billing unit is: traffic billed by hour (TRAFFIC_POSTPAID_BY_HOUR).
     * @param ChargeUnit Subsequent billing unit, used in postpaid mode. Valid values:

HOUR: indicates that the billing unit is calculated on an hourly basis. Currently, the scenarios involving this billing unit include: instances billed by hour (POSTPAID_BY_HOUR) and bandwidth billed by hour (BANDWIDTH_POSTPAID_BY_HOUR):
GB: indicates that the billing unit is calculated on a per-GB basis. Currently, the scenario involving this billing unit is: traffic billed by hour (TRAFFIC_POSTPAID_BY_HOUR).
     */
    public void setChargeUnit(String ChargeUnit) {
        this.ChargeUnit = ChargeUnit;
    }

    /**
     * Get Discounted price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as UnitPriceDiscount
float, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours. 
     * @return UnitPriceDiscount Discounted price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as UnitPriceDiscount
float, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
     */
    public Float getUnitPriceDiscount() {
        return this.UnitPriceDiscount;
    }

    /**
     * Set Discounted price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as UnitPriceDiscount
float, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
     * @param UnitPriceDiscount Discounted price of the total subsequent fees, used in postpaid mode, in the unit of CNY.

If other time range items are returned, such as UnitPriceDiscount
float, this item represents the time range of (0, 96) hours; if no other time range items are returned, this item represents the full time range, that is, (0, ∞) hours.
     */
    public void setUnitPriceDiscount(Float UnitPriceDiscount) {
        this.UnitPriceDiscount = UnitPriceDiscount;
    }

    public ItemPrice() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ItemPrice(ItemPrice source) {
        if (source.OriginalPrice != null) {
            this.OriginalPrice = new Float(source.OriginalPrice);
        }
        if (source.DiscountPrice != null) {
            this.DiscountPrice = new Float(source.DiscountPrice);
        }
        if (source.Discount != null) {
            this.Discount = new Float(source.Discount);
        }
        if (source.UnitPrice != null) {
            this.UnitPrice = new Float(source.UnitPrice);
        }
        if (source.DiscountUnitPrice != null) {
            this.DiscountUnitPrice = new Float(source.DiscountUnitPrice);
        }
        if (source.ChargeUnit != null) {
            this.ChargeUnit = new String(source.ChargeUnit);
        }
        if (source.UnitPriceDiscount != null) {
            this.UnitPriceDiscount = new Float(source.UnitPriceDiscount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "OriginalPrice", this.OriginalPrice);
        this.setParamSimple(map, prefix + "DiscountPrice", this.DiscountPrice);
        this.setParamSimple(map, prefix + "Discount", this.Discount);
        this.setParamSimple(map, prefix + "UnitPrice", this.UnitPrice);
        this.setParamSimple(map, prefix + "DiscountUnitPrice", this.DiscountUnitPrice);
        this.setParamSimple(map, prefix + "ChargeUnit", this.ChargeUnit);
        this.setParamSimple(map, prefix + "UnitPriceDiscount", this.UnitPriceDiscount);

    }
}

