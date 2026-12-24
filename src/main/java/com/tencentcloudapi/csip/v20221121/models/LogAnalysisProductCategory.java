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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LogAnalysisProductCategory extends AbstractModel {

    /**
    * Product name.
    */
    @SerializedName("Product")
    @Expose
    private String Product;

    /**
    * Product name.
    */
    @SerializedName("ProductName")
    @Expose
    private String ProductName;

    /**
    * Product category.
    */
    @SerializedName("LogCategory")
    @Expose
    private String LogCategory;

    /**
    * Product category name.
    */
    @SerializedName("LogCategoryName")
    @Expose
    private String LogCategoryName;

    /**
    * Product subcategory.
    */
    @SerializedName("LogSubCategory")
    @Expose
    private KeyValue [] LogSubCategory;

    /**
     * Get Product name. 
     * @return Product Product name.
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set Product name.
     * @param Product Product name.
     */
    public void setProduct(String Product) {
        this.Product = Product;
    }

    /**
     * Get Product name. 
     * @return ProductName Product name.
     */
    public String getProductName() {
        return this.ProductName;
    }

    /**
     * Set Product name.
     * @param ProductName Product name.
     */
    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }

    /**
     * Get Product category. 
     * @return LogCategory Product category.
     */
    public String getLogCategory() {
        return this.LogCategory;
    }

    /**
     * Set Product category.
     * @param LogCategory Product category.
     */
    public void setLogCategory(String LogCategory) {
        this.LogCategory = LogCategory;
    }

    /**
     * Get Product category name. 
     * @return LogCategoryName Product category name.
     */
    public String getLogCategoryName() {
        return this.LogCategoryName;
    }

    /**
     * Set Product category name.
     * @param LogCategoryName Product category name.
     */
    public void setLogCategoryName(String LogCategoryName) {
        this.LogCategoryName = LogCategoryName;
    }

    /**
     * Get Product subcategory. 
     * @return LogSubCategory Product subcategory.
     */
    public KeyValue [] getLogSubCategory() {
        return this.LogSubCategory;
    }

    /**
     * Set Product subcategory.
     * @param LogSubCategory Product subcategory.
     */
    public void setLogSubCategory(KeyValue [] LogSubCategory) {
        this.LogSubCategory = LogSubCategory;
    }

    public LogAnalysisProductCategory() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisProductCategory(LogAnalysisProductCategory source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.ProductName != null) {
            this.ProductName = new String(source.ProductName);
        }
        if (source.LogCategory != null) {
            this.LogCategory = new String(source.LogCategory);
        }
        if (source.LogCategoryName != null) {
            this.LogCategoryName = new String(source.LogCategoryName);
        }
        if (source.LogSubCategory != null) {
            this.LogSubCategory = new KeyValue[source.LogSubCategory.length];
            for (int i = 0; i < source.LogSubCategory.length; i++) {
                this.LogSubCategory[i] = new KeyValue(source.LogSubCategory[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Product", this.Product);
        this.setParamSimple(map, prefix + "ProductName", this.ProductName);
        this.setParamSimple(map, prefix + "LogCategory", this.LogCategory);
        this.setParamSimple(map, prefix + "LogCategoryName", this.LogCategoryName);
        this.setParamArrayObj(map, prefix + "LogSubCategory.", this.LogSubCategory);

    }
}

