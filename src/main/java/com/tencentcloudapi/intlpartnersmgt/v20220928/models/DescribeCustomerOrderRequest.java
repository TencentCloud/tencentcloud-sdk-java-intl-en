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
package com.tencentcloudapi.intlpartnersmgt.v20220928.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeCustomerOrderRequest extends AbstractModel {

    /**
    * <p>Start point of the query time window. Filter by order `create_time`. Must be in the same year as `end_time`.</p><p>Parameter format: Time format yyyy-MM-dd HH:mm:ss, for example, 2026-07-23 15:04:05</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>End point of the query time window. Filter by order `create_time`. Must be in the same year as `start_time`.</p><p>Parameter format: Time format yyyy-MM-dd HH:mm:ss, for example, 2026-10-22 15:04:05</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>UIN of the queried sub-customer.</p>
    */
    @SerializedName("CustomerUin")
    @Expose
    private Long CustomerUin;

    /**
    * <p>Sub-customer type: `Customer` = direct sub-customer, `ResellerCustomer` = indirect sub-customer (sub-customer under a second-level distributor). Only a master distributor can pass `ResellerCustomer`; otherwise, no permission is returned. A sub-customer does not need to pass this parameter when querying itself.</p><p>Valid values:</p><ul><li>`Customer`: direct sub-customer</li><li>`ResellerCustomer`: indirect sub-customer</li></ul>
    */
    @SerializedName("CustomerUinType")
    @Expose
    private String CustomerUinType;

    /**
    * <p>Number of entries per page.</p><p>Value range: [1, 200]</p><p>Default value: 10</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>Page number.</p>
    */
    @SerializedName("Page")
    @Expose
    private Long Page;

    /**
    * <p>Order display status. Multiple values are supported with OR: 1 = unpaid, 2 = processing, 5 = completed, 6 = refunded, 7 = canceled, 8 = expired, 9 = shipment failed and refunded. Passing other values returns a parameter error.</p>
    */
    @SerializedName("Status")
    @Expose
    private Long [] Status;

    /**
    * <p>Sub-order number.</p>
    */
    @SerializedName("OrderId")
    @Expose
    private String OrderId;

    /**
    * <p>Main order number.</p>
    */
    @SerializedName("BigDealId")
    @Expose
    private String BigDealId;

    /**
     * Get <p>Start point of the query time window. Filter by order `create_time`. Must be in the same year as `end_time`.</p><p>Parameter format: Time format yyyy-MM-dd HH:mm:ss, for example, 2026-07-23 15:04:05</p> 
     * @return StartTime <p>Start point of the query time window. Filter by order `create_time`. Must be in the same year as `end_time`.</p><p>Parameter format: Time format yyyy-MM-dd HH:mm:ss, for example, 2026-07-23 15:04:05</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Start point of the query time window. Filter by order `create_time`. Must be in the same year as `end_time`.</p><p>Parameter format: Time format yyyy-MM-dd HH:mm:ss, for example, 2026-07-23 15:04:05</p>
     * @param StartTime <p>Start point of the query time window. Filter by order `create_time`. Must be in the same year as `end_time`.</p><p>Parameter format: Time format yyyy-MM-dd HH:mm:ss, for example, 2026-07-23 15:04:05</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>End point of the query time window. Filter by order `create_time`. Must be in the same year as `start_time`.</p><p>Parameter format: Time format yyyy-MM-dd HH:mm:ss, for example, 2026-10-22 15:04:05</p> 
     * @return EndTime <p>End point of the query time window. Filter by order `create_time`. Must be in the same year as `start_time`.</p><p>Parameter format: Time format yyyy-MM-dd HH:mm:ss, for example, 2026-10-22 15:04:05</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>End point of the query time window. Filter by order `create_time`. Must be in the same year as `start_time`.</p><p>Parameter format: Time format yyyy-MM-dd HH:mm:ss, for example, 2026-10-22 15:04:05</p>
     * @param EndTime <p>End point of the query time window. Filter by order `create_time`. Must be in the same year as `start_time`.</p><p>Parameter format: Time format yyyy-MM-dd HH:mm:ss, for example, 2026-10-22 15:04:05</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>UIN of the queried sub-customer.</p> 
     * @return CustomerUin <p>UIN of the queried sub-customer.</p>
     */
    public Long getCustomerUin() {
        return this.CustomerUin;
    }

    /**
     * Set <p>UIN of the queried sub-customer.</p>
     * @param CustomerUin <p>UIN of the queried sub-customer.</p>
     */
    public void setCustomerUin(Long CustomerUin) {
        this.CustomerUin = CustomerUin;
    }

    /**
     * Get <p>Sub-customer type: `Customer` = direct sub-customer, `ResellerCustomer` = indirect sub-customer (sub-customer under a second-level distributor). Only a master distributor can pass `ResellerCustomer`; otherwise, no permission is returned. A sub-customer does not need to pass this parameter when querying itself.</p><p>Valid values:</p><ul><li>`Customer`: direct sub-customer</li><li>`ResellerCustomer`: indirect sub-customer</li></ul> 
     * @return CustomerUinType <p>Sub-customer type: `Customer` = direct sub-customer, `ResellerCustomer` = indirect sub-customer (sub-customer under a second-level distributor). Only a master distributor can pass `ResellerCustomer`; otherwise, no permission is returned. A sub-customer does not need to pass this parameter when querying itself.</p><p>Valid values:</p><ul><li>`Customer`: direct sub-customer</li><li>`ResellerCustomer`: indirect sub-customer</li></ul>
     */
    public String getCustomerUinType() {
        return this.CustomerUinType;
    }

    /**
     * Set <p>Sub-customer type: `Customer` = direct sub-customer, `ResellerCustomer` = indirect sub-customer (sub-customer under a second-level distributor). Only a master distributor can pass `ResellerCustomer`; otherwise, no permission is returned. A sub-customer does not need to pass this parameter when querying itself.</p><p>Valid values:</p><ul><li>`Customer`: direct sub-customer</li><li>`ResellerCustomer`: indirect sub-customer</li></ul>
     * @param CustomerUinType <p>Sub-customer type: `Customer` = direct sub-customer, `ResellerCustomer` = indirect sub-customer (sub-customer under a second-level distributor). Only a master distributor can pass `ResellerCustomer`; otherwise, no permission is returned. A sub-customer does not need to pass this parameter when querying itself.</p><p>Valid values:</p><ul><li>`Customer`: direct sub-customer</li><li>`ResellerCustomer`: indirect sub-customer</li></ul>
     */
    public void setCustomerUinType(String CustomerUinType) {
        this.CustomerUinType = CustomerUinType;
    }

    /**
     * Get <p>Number of entries per page.</p><p>Value range: [1, 200]</p><p>Default value: 10</p> 
     * @return PageSize <p>Number of entries per page.</p><p>Value range: [1, 200]</p><p>Default value: 10</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>Number of entries per page.</p><p>Value range: [1, 200]</p><p>Default value: 10</p>
     * @param PageSize <p>Number of entries per page.</p><p>Value range: [1, 200]</p><p>Default value: 10</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>Page number.</p> 
     * @return Page <p>Page number.</p>
     */
    public Long getPage() {
        return this.Page;
    }

    /**
     * Set <p>Page number.</p>
     * @param Page <p>Page number.</p>
     */
    public void setPage(Long Page) {
        this.Page = Page;
    }

    /**
     * Get <p>Order display status. Multiple values are supported with OR: 1 = unpaid, 2 = processing, 5 = completed, 6 = refunded, 7 = canceled, 8 = expired, 9 = shipment failed and refunded. Passing other values returns a parameter error.</p> 
     * @return Status <p>Order display status. Multiple values are supported with OR: 1 = unpaid, 2 = processing, 5 = completed, 6 = refunded, 7 = canceled, 8 = expired, 9 = shipment failed and refunded. Passing other values returns a parameter error.</p>
     */
    public Long [] getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Order display status. Multiple values are supported with OR: 1 = unpaid, 2 = processing, 5 = completed, 6 = refunded, 7 = canceled, 8 = expired, 9 = shipment failed and refunded. Passing other values returns a parameter error.</p>
     * @param Status <p>Order display status. Multiple values are supported with OR: 1 = unpaid, 2 = processing, 5 = completed, 6 = refunded, 7 = canceled, 8 = expired, 9 = shipment failed and refunded. Passing other values returns a parameter error.</p>
     */
    public void setStatus(Long [] Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Sub-order number.</p> 
     * @return OrderId <p>Sub-order number.</p>
     */
    public String getOrderId() {
        return this.OrderId;
    }

    /**
     * Set <p>Sub-order number.</p>
     * @param OrderId <p>Sub-order number.</p>
     */
    public void setOrderId(String OrderId) {
        this.OrderId = OrderId;
    }

    /**
     * Get <p>Main order number.</p> 
     * @return BigDealId <p>Main order number.</p>
     */
    public String getBigDealId() {
        return this.BigDealId;
    }

    /**
     * Set <p>Main order number.</p>
     * @param BigDealId <p>Main order number.</p>
     */
    public void setBigDealId(String BigDealId) {
        this.BigDealId = BigDealId;
    }

    public DescribeCustomerOrderRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCustomerOrderRequest(DescribeCustomerOrderRequest source) {
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.CustomerUin != null) {
            this.CustomerUin = new Long(source.CustomerUin);
        }
        if (source.CustomerUinType != null) {
            this.CustomerUinType = new String(source.CustomerUinType);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.Page != null) {
            this.Page = new Long(source.Page);
        }
        if (source.Status != null) {
            this.Status = new Long[source.Status.length];
            for (int i = 0; i < source.Status.length; i++) {
                this.Status[i] = new Long(source.Status[i]);
            }
        }
        if (source.OrderId != null) {
            this.OrderId = new String(source.OrderId);
        }
        if (source.BigDealId != null) {
            this.BigDealId = new String(source.BigDealId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "CustomerUin", this.CustomerUin);
        this.setParamSimple(map, prefix + "CustomerUinType", this.CustomerUinType);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "Page", this.Page);
        this.setParamArraySimple(map, prefix + "Status.", this.Status);
        this.setParamSimple(map, prefix + "OrderId", this.OrderId);
        this.setParamSimple(map, prefix + "BigDealId", this.BigDealId);

    }
}

