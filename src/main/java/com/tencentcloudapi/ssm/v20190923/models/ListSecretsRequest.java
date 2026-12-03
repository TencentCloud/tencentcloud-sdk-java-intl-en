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
package com.tencentcloudapi.ssm.v20190923.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ListSecretsRequest extends AbstractModel {

    /**
    * <p>Start position of the query list, starting from 0. The default value is 0 if not set.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Maximum number of results returned for a single query. The default value is 20 if it is set to 0 or not set.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Sorting method by creation time. The default value is 0, which indicates descending order. 1 indicates ascending order.</p>
    */
    @SerializedName("OrderType")
    @Expose
    private Long OrderType;

    /**
    * <p>Filters by credential status.<br>The default value is 0, which indicates querying all.<br>1 -- Indicates querying the list of Enabled credentials.<br>2 -- Indicates querying the list of Disabled credentials.<br>3 -- Indicates querying the list of PendingDelete credentials.<br>4 -- Indicates PendingCreate.<br>5 -- Indicates CreateFailed.<br>The PendingCreate and CreateFailed statuses only take effect when SecretType is a cloud product credential.</p>
    */
    @SerializedName("State")
    @Expose
    private Long State;

    /**
    * <p>Filters by credential name. An empty value indicates no filtering.</p>
    */
    @SerializedName("SearchSecretName")
    @Expose
    private String SearchSecretName;

    /**
    * <p>Tag filter condition.</p>
    */
    @SerializedName("TagFilters")
    @Expose
    private TagFilter [] TagFilters;

    /**
    * <p>0 -- Indicates a user-defined credential. The default value is 0.<br>1 -- Indicates a user cloud product credential.<br>2 -- Indicates an SSH key pair credential.<br>3 -- Indicates a cloud API key pair credential.</p>
    */
    @SerializedName("SecretType")
    @Expose
    private Long SecretType;

    /**
    * <p>This parameter only takes effect when the SecretType parameter value is 1.<br>When the SecretType value is 1:<br>If the ProductName value is empty, it indicates querying all types of cloud product credentials.<br>If the ProductName value is a specified cloud product value such as Mysql, it indicates querying Mysql database credentials.<br>If the ProductName value contains multiple cloud product values, such as Mysql,Tdsql-mysql,Tdsql_C_Mysql (multiple values separated by commas), it indicates querying credentials of three cloud product types.<br>For the supported cloud product list, call the DescribeSupportedProducts API.</p>
    */
    @SerializedName("ProductName")
    @Expose
    private String ProductName;

    /**
    * <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Soft key encryption</li></ul><p>Default value: 0</p>
    */
    @SerializedName("EncryptType")
    @Expose
    private Long EncryptType;

    /**
    * <p>Cloud product instance ID</p>
    */
    @SerializedName("InstanceID")
    @Expose
    private String InstanceID;

    /**
     * Get <p>Start position of the query list, starting from 0. The default value is 0 if not set.</p> 
     * @return Offset <p>Start position of the query list, starting from 0. The default value is 0 if not set.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Start position of the query list, starting from 0. The default value is 0 if not set.</p>
     * @param Offset <p>Start position of the query list, starting from 0. The default value is 0 if not set.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Maximum number of results returned for a single query. The default value is 20 if it is set to 0 or not set.</p> 
     * @return Limit <p>Maximum number of results returned for a single query. The default value is 20 if it is set to 0 or not set.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Maximum number of results returned for a single query. The default value is 20 if it is set to 0 or not set.</p>
     * @param Limit <p>Maximum number of results returned for a single query. The default value is 20 if it is set to 0 or not set.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Sorting method by creation time. The default value is 0, which indicates descending order. 1 indicates ascending order.</p> 
     * @return OrderType <p>Sorting method by creation time. The default value is 0, which indicates descending order. 1 indicates ascending order.</p>
     */
    public Long getOrderType() {
        return this.OrderType;
    }

    /**
     * Set <p>Sorting method by creation time. The default value is 0, which indicates descending order. 1 indicates ascending order.</p>
     * @param OrderType <p>Sorting method by creation time. The default value is 0, which indicates descending order. 1 indicates ascending order.</p>
     */
    public void setOrderType(Long OrderType) {
        this.OrderType = OrderType;
    }

    /**
     * Get <p>Filters by credential status.<br>The default value is 0, which indicates querying all.<br>1 -- Indicates querying the list of Enabled credentials.<br>2 -- Indicates querying the list of Disabled credentials.<br>3 -- Indicates querying the list of PendingDelete credentials.<br>4 -- Indicates PendingCreate.<br>5 -- Indicates CreateFailed.<br>The PendingCreate and CreateFailed statuses only take effect when SecretType is a cloud product credential.</p> 
     * @return State <p>Filters by credential status.<br>The default value is 0, which indicates querying all.<br>1 -- Indicates querying the list of Enabled credentials.<br>2 -- Indicates querying the list of Disabled credentials.<br>3 -- Indicates querying the list of PendingDelete credentials.<br>4 -- Indicates PendingCreate.<br>5 -- Indicates CreateFailed.<br>The PendingCreate and CreateFailed statuses only take effect when SecretType is a cloud product credential.</p>
     */
    public Long getState() {
        return this.State;
    }

    /**
     * Set <p>Filters by credential status.<br>The default value is 0, which indicates querying all.<br>1 -- Indicates querying the list of Enabled credentials.<br>2 -- Indicates querying the list of Disabled credentials.<br>3 -- Indicates querying the list of PendingDelete credentials.<br>4 -- Indicates PendingCreate.<br>5 -- Indicates CreateFailed.<br>The PendingCreate and CreateFailed statuses only take effect when SecretType is a cloud product credential.</p>
     * @param State <p>Filters by credential status.<br>The default value is 0, which indicates querying all.<br>1 -- Indicates querying the list of Enabled credentials.<br>2 -- Indicates querying the list of Disabled credentials.<br>3 -- Indicates querying the list of PendingDelete credentials.<br>4 -- Indicates PendingCreate.<br>5 -- Indicates CreateFailed.<br>The PendingCreate and CreateFailed statuses only take effect when SecretType is a cloud product credential.</p>
     */
    public void setState(Long State) {
        this.State = State;
    }

    /**
     * Get <p>Filters by credential name. An empty value indicates no filtering.</p> 
     * @return SearchSecretName <p>Filters by credential name. An empty value indicates no filtering.</p>
     */
    public String getSearchSecretName() {
        return this.SearchSecretName;
    }

    /**
     * Set <p>Filters by credential name. An empty value indicates no filtering.</p>
     * @param SearchSecretName <p>Filters by credential name. An empty value indicates no filtering.</p>
     */
    public void setSearchSecretName(String SearchSecretName) {
        this.SearchSecretName = SearchSecretName;
    }

    /**
     * Get <p>Tag filter condition.</p> 
     * @return TagFilters <p>Tag filter condition.</p>
     */
    public TagFilter [] getTagFilters() {
        return this.TagFilters;
    }

    /**
     * Set <p>Tag filter condition.</p>
     * @param TagFilters <p>Tag filter condition.</p>
     */
    public void setTagFilters(TagFilter [] TagFilters) {
        this.TagFilters = TagFilters;
    }

    /**
     * Get <p>0 -- Indicates a user-defined credential. The default value is 0.<br>1 -- Indicates a user cloud product credential.<br>2 -- Indicates an SSH key pair credential.<br>3 -- Indicates a cloud API key pair credential.</p> 
     * @return SecretType <p>0 -- Indicates a user-defined credential. The default value is 0.<br>1 -- Indicates a user cloud product credential.<br>2 -- Indicates an SSH key pair credential.<br>3 -- Indicates a cloud API key pair credential.</p>
     */
    public Long getSecretType() {
        return this.SecretType;
    }

    /**
     * Set <p>0 -- Indicates a user-defined credential. The default value is 0.<br>1 -- Indicates a user cloud product credential.<br>2 -- Indicates an SSH key pair credential.<br>3 -- Indicates a cloud API key pair credential.</p>
     * @param SecretType <p>0 -- Indicates a user-defined credential. The default value is 0.<br>1 -- Indicates a user cloud product credential.<br>2 -- Indicates an SSH key pair credential.<br>3 -- Indicates a cloud API key pair credential.</p>
     */
    public void setSecretType(Long SecretType) {
        this.SecretType = SecretType;
    }

    /**
     * Get <p>This parameter only takes effect when the SecretType parameter value is 1.<br>When the SecretType value is 1:<br>If the ProductName value is empty, it indicates querying all types of cloud product credentials.<br>If the ProductName value is a specified cloud product value such as Mysql, it indicates querying Mysql database credentials.<br>If the ProductName value contains multiple cloud product values, such as Mysql,Tdsql-mysql,Tdsql_C_Mysql (multiple values separated by commas), it indicates querying credentials of three cloud product types.<br>For the supported cloud product list, call the DescribeSupportedProducts API.</p> 
     * @return ProductName <p>This parameter only takes effect when the SecretType parameter value is 1.<br>When the SecretType value is 1:<br>If the ProductName value is empty, it indicates querying all types of cloud product credentials.<br>If the ProductName value is a specified cloud product value such as Mysql, it indicates querying Mysql database credentials.<br>If the ProductName value contains multiple cloud product values, such as Mysql,Tdsql-mysql,Tdsql_C_Mysql (multiple values separated by commas), it indicates querying credentials of three cloud product types.<br>For the supported cloud product list, call the DescribeSupportedProducts API.</p>
     */
    public String getProductName() {
        return this.ProductName;
    }

    /**
     * Set <p>This parameter only takes effect when the SecretType parameter value is 1.<br>When the SecretType value is 1:<br>If the ProductName value is empty, it indicates querying all types of cloud product credentials.<br>If the ProductName value is a specified cloud product value such as Mysql, it indicates querying Mysql database credentials.<br>If the ProductName value contains multiple cloud product values, such as Mysql,Tdsql-mysql,Tdsql_C_Mysql (multiple values separated by commas), it indicates querying credentials of three cloud product types.<br>For the supported cloud product list, call the DescribeSupportedProducts API.</p>
     * @param ProductName <p>This parameter only takes effect when the SecretType parameter value is 1.<br>When the SecretType value is 1:<br>If the ProductName value is empty, it indicates querying all types of cloud product credentials.<br>If the ProductName value is a specified cloud product value such as Mysql, it indicates querying Mysql database credentials.<br>If the ProductName value contains multiple cloud product values, such as Mysql,Tdsql-mysql,Tdsql_C_Mysql (multiple values separated by commas), it indicates querying credentials of three cloud product types.<br>For the supported cloud product list, call the DescribeSupportedProducts API.</p>
     */
    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }

    /**
     * Get <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Soft key encryption</li></ul><p>Default value: 0</p> 
     * @return EncryptType <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Soft key encryption</li></ul><p>Default value: 0</p>
     */
    public Long getEncryptType() {
        return this.EncryptType;
    }

    /**
     * Set <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Soft key encryption</li></ul><p>Default value: 0</p>
     * @param EncryptType <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Soft key encryption</li></ul><p>Default value: 0</p>
     */
    public void setEncryptType(Long EncryptType) {
        this.EncryptType = EncryptType;
    }

    /**
     * Get <p>Cloud product instance ID</p> 
     * @return InstanceID <p>Cloud product instance ID</p>
     */
    public String getInstanceID() {
        return this.InstanceID;
    }

    /**
     * Set <p>Cloud product instance ID</p>
     * @param InstanceID <p>Cloud product instance ID</p>
     */
    public void setInstanceID(String InstanceID) {
        this.InstanceID = InstanceID;
    }

    public ListSecretsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListSecretsRequest(ListSecretsRequest source) {
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.OrderType != null) {
            this.OrderType = new Long(source.OrderType);
        }
        if (source.State != null) {
            this.State = new Long(source.State);
        }
        if (source.SearchSecretName != null) {
            this.SearchSecretName = new String(source.SearchSecretName);
        }
        if (source.TagFilters != null) {
            this.TagFilters = new TagFilter[source.TagFilters.length];
            for (int i = 0; i < source.TagFilters.length; i++) {
                this.TagFilters[i] = new TagFilter(source.TagFilters[i]);
            }
        }
        if (source.SecretType != null) {
            this.SecretType = new Long(source.SecretType);
        }
        if (source.ProductName != null) {
            this.ProductName = new String(source.ProductName);
        }
        if (source.EncryptType != null) {
            this.EncryptType = new Long(source.EncryptType);
        }
        if (source.InstanceID != null) {
            this.InstanceID = new String(source.InstanceID);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "OrderType", this.OrderType);
        this.setParamSimple(map, prefix + "State", this.State);
        this.setParamSimple(map, prefix + "SearchSecretName", this.SearchSecretName);
        this.setParamArrayObj(map, prefix + "TagFilters.", this.TagFilters);
        this.setParamSimple(map, prefix + "SecretType", this.SecretType);
        this.setParamSimple(map, prefix + "ProductName", this.ProductName);
        this.setParamSimple(map, prefix + "EncryptType", this.EncryptType);
        this.setParamSimple(map, prefix + "InstanceID", this.InstanceID);

    }
}

