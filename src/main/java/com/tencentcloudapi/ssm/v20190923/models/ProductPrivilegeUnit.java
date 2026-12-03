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

public class ProductPrivilegeUnit extends AbstractModel {

    /**
    * Permission name. Currently supported options:
GlobalPrivileges
DatabasePrivileges
TablePrivileges
ColumnPrivileges

When the permission is DatabasePrivileges, the database name must be specified through the Database parameter;

When the permission is TablePrivileges, the database name and the table name in the database must be specified through the Database and TableName parameters;

When the permission is ColumnPrivileges, the database, the table name in the database, and the column name in the table must be specified through the Database, TableName, and CoulmnName parameters.
    */
    @SerializedName("PrivilegeName")
    @Expose
    private String PrivilegeName;

    /**
    * List of permissions.
For Mysql, the optional permission values are:

1. For GlobalPrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "PROCESS", "DROP","REFERENCES","INDEX","ALTER","SHOW DATABASES","CREATE TEMPORARY TABLES","LOCK TABLES","EXECUTE","CREATE VIEW","SHOW VIEW","CREATE ROUTINE","ALTER ROUTINE","EVENT","TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

2. For DatabasePrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "DROP","REFERENCES","INDEX","ALTER","CREATE TEMPORARY TABLES","LOCK TABLES","EXECUTE","CREATE VIEW","SHOW VIEW","CREATE ROUTINE","ALTER ROUTINE","EVENT","TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

3. For TablePrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "DROP","REFERENCES","INDEX","ALTER","CREATE VIEW","SHOW VIEW", "TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

4. For ColumnPrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","REFERENCES".
Note: If this parameter is not passed, the permission will be cleared.
    */
    @SerializedName("Privileges")
    @Expose
    private String [] Privileges;

    /**
    * This value is valid only when PrivilegeName is DatabasePrivileges.
    */
    @SerializedName("Database")
    @Expose
    private String Database;

    /**
    * This value is valid only when PrivilegeName is TablePrivileges, and in this case, Database must be filled in to explicitly specify the database instance.
    */
    @SerializedName("TableName")
    @Expose
    private String TableName;

    /**
    * This value is valid only when PrivilegeName is ColumnPrivileges, and in this case, the following must be filled in:
Database - explicitly specifies the database instance.
TableName - explicitly specifies the table.
    */
    @SerializedName("ColumnName")
    @Expose
    private String ColumnName;

    /**
    * This value is valid only when PrivilegeName is SchemaPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
    */
    @SerializedName("SchemaName")
    @Expose
    private String SchemaName;

    /**
    * This value is valid only when PrivilegeName is SequencePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
    */
    @SerializedName("SequenceName")
    @Expose
    private String SequenceName;

    /**
    * This value is valid only when PrivilegeName is ProcedurePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
    */
    @SerializedName("ProcedureName")
    @Expose
    private String ProcedureName;

    /**
    * This value is valid only when PrivilegeName is TypePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
    */
    @SerializedName("TypeName")
    @Expose
    private String TypeName;

    /**
    * This value is valid only when PrivilegeName is FunctionPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
    */
    @SerializedName("FunctionName")
    @Expose
    private String FunctionName;

    /**
    * This value is valid only when PrivilegeName is ViewPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
    */
    @SerializedName("ViewName")
    @Expose
    private String ViewName;

    /**
    * This value is valid only when PrivilegeName is MatviewPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
    */
    @SerializedName("MatviewName")
    @Expose
    private String MatviewName;

    /**
     * Get Permission name. Currently supported options:
GlobalPrivileges
DatabasePrivileges
TablePrivileges
ColumnPrivileges

When the permission is DatabasePrivileges, the database name must be specified through the Database parameter;

When the permission is TablePrivileges, the database name and the table name in the database must be specified through the Database and TableName parameters;

When the permission is ColumnPrivileges, the database, the table name in the database, and the column name in the table must be specified through the Database, TableName, and CoulmnName parameters. 
     * @return PrivilegeName Permission name. Currently supported options:
GlobalPrivileges
DatabasePrivileges
TablePrivileges
ColumnPrivileges

When the permission is DatabasePrivileges, the database name must be specified through the Database parameter;

When the permission is TablePrivileges, the database name and the table name in the database must be specified through the Database and TableName parameters;

When the permission is ColumnPrivileges, the database, the table name in the database, and the column name in the table must be specified through the Database, TableName, and CoulmnName parameters.
     */
    public String getPrivilegeName() {
        return this.PrivilegeName;
    }

    /**
     * Set Permission name. Currently supported options:
GlobalPrivileges
DatabasePrivileges
TablePrivileges
ColumnPrivileges

When the permission is DatabasePrivileges, the database name must be specified through the Database parameter;

When the permission is TablePrivileges, the database name and the table name in the database must be specified through the Database and TableName parameters;

When the permission is ColumnPrivileges, the database, the table name in the database, and the column name in the table must be specified through the Database, TableName, and CoulmnName parameters.
     * @param PrivilegeName Permission name. Currently supported options:
GlobalPrivileges
DatabasePrivileges
TablePrivileges
ColumnPrivileges

When the permission is DatabasePrivileges, the database name must be specified through the Database parameter;

When the permission is TablePrivileges, the database name and the table name in the database must be specified through the Database and TableName parameters;

When the permission is ColumnPrivileges, the database, the table name in the database, and the column name in the table must be specified through the Database, TableName, and CoulmnName parameters.
     */
    public void setPrivilegeName(String PrivilegeName) {
        this.PrivilegeName = PrivilegeName;
    }

    /**
     * Get List of permissions.
For Mysql, the optional permission values are:

1. For GlobalPrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "PROCESS", "DROP","REFERENCES","INDEX","ALTER","SHOW DATABASES","CREATE TEMPORARY TABLES","LOCK TABLES","EXECUTE","CREATE VIEW","SHOW VIEW","CREATE ROUTINE","ALTER ROUTINE","EVENT","TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

2. For DatabasePrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "DROP","REFERENCES","INDEX","ALTER","CREATE TEMPORARY TABLES","LOCK TABLES","EXECUTE","CREATE VIEW","SHOW VIEW","CREATE ROUTINE","ALTER ROUTINE","EVENT","TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

3. For TablePrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "DROP","REFERENCES","INDEX","ALTER","CREATE VIEW","SHOW VIEW", "TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

4. For ColumnPrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","REFERENCES".
Note: If this parameter is not passed, the permission will be cleared. 
     * @return Privileges List of permissions.
For Mysql, the optional permission values are:

1. For GlobalPrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "PROCESS", "DROP","REFERENCES","INDEX","ALTER","SHOW DATABASES","CREATE TEMPORARY TABLES","LOCK TABLES","EXECUTE","CREATE VIEW","SHOW VIEW","CREATE ROUTINE","ALTER ROUTINE","EVENT","TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

2. For DatabasePrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "DROP","REFERENCES","INDEX","ALTER","CREATE TEMPORARY TABLES","LOCK TABLES","EXECUTE","CREATE VIEW","SHOW VIEW","CREATE ROUTINE","ALTER ROUTINE","EVENT","TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

3. For TablePrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "DROP","REFERENCES","INDEX","ALTER","CREATE VIEW","SHOW VIEW", "TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

4. For ColumnPrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","REFERENCES".
Note: If this parameter is not passed, the permission will be cleared.
     */
    public String [] getPrivileges() {
        return this.Privileges;
    }

    /**
     * Set List of permissions.
For Mysql, the optional permission values are:

1. For GlobalPrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "PROCESS", "DROP","REFERENCES","INDEX","ALTER","SHOW DATABASES","CREATE TEMPORARY TABLES","LOCK TABLES","EXECUTE","CREATE VIEW","SHOW VIEW","CREATE ROUTINE","ALTER ROUTINE","EVENT","TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

2. For DatabasePrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "DROP","REFERENCES","INDEX","ALTER","CREATE TEMPORARY TABLES","LOCK TABLES","EXECUTE","CREATE VIEW","SHOW VIEW","CREATE ROUTINE","ALTER ROUTINE","EVENT","TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

3. For TablePrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "DROP","REFERENCES","INDEX","ALTER","CREATE VIEW","SHOW VIEW", "TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

4. For ColumnPrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","REFERENCES".
Note: If this parameter is not passed, the permission will be cleared.
     * @param Privileges List of permissions.
For Mysql, the optional permission values are:

1. For GlobalPrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "PROCESS", "DROP","REFERENCES","INDEX","ALTER","SHOW DATABASES","CREATE TEMPORARY TABLES","LOCK TABLES","EXECUTE","CREATE VIEW","SHOW VIEW","CREATE ROUTINE","ALTER ROUTINE","EVENT","TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

2. For DatabasePrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "DROP","REFERENCES","INDEX","ALTER","CREATE TEMPORARY TABLES","LOCK TABLES","EXECUTE","CREATE VIEW","SHOW VIEW","CREATE ROUTINE","ALTER ROUTINE","EVENT","TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

3. For TablePrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","DELETE","CREATE", "DROP","REFERENCES","INDEX","ALTER","CREATE VIEW","SHOW VIEW", "TRIGGER".
Note: If this parameter is not passed, the permission will be cleared.

4. For ColumnPrivileges, the optional permission values are: "SELECT","INSERT","UPDATE","REFERENCES".
Note: If this parameter is not passed, the permission will be cleared.
     */
    public void setPrivileges(String [] Privileges) {
        this.Privileges = Privileges;
    }

    /**
     * Get This value is valid only when PrivilegeName is DatabasePrivileges. 
     * @return Database This value is valid only when PrivilegeName is DatabasePrivileges.
     */
    public String getDatabase() {
        return this.Database;
    }

    /**
     * Set This value is valid only when PrivilegeName is DatabasePrivileges.
     * @param Database This value is valid only when PrivilegeName is DatabasePrivileges.
     */
    public void setDatabase(String Database) {
        this.Database = Database;
    }

    /**
     * Get This value is valid only when PrivilegeName is TablePrivileges, and in this case, Database must be filled in to explicitly specify the database instance. 
     * @return TableName This value is valid only when PrivilegeName is TablePrivileges, and in this case, Database must be filled in to explicitly specify the database instance.
     */
    public String getTableName() {
        return this.TableName;
    }

    /**
     * Set This value is valid only when PrivilegeName is TablePrivileges, and in this case, Database must be filled in to explicitly specify the database instance.
     * @param TableName This value is valid only when PrivilegeName is TablePrivileges, and in this case, Database must be filled in to explicitly specify the database instance.
     */
    public void setTableName(String TableName) {
        this.TableName = TableName;
    }

    /**
     * Get This value is valid only when PrivilegeName is ColumnPrivileges, and in this case, the following must be filled in:
Database - explicitly specifies the database instance.
TableName - explicitly specifies the table. 
     * @return ColumnName This value is valid only when PrivilegeName is ColumnPrivileges, and in this case, the following must be filled in:
Database - explicitly specifies the database instance.
TableName - explicitly specifies the table.
     */
    public String getColumnName() {
        return this.ColumnName;
    }

    /**
     * Set This value is valid only when PrivilegeName is ColumnPrivileges, and in this case, the following must be filled in:
Database - explicitly specifies the database instance.
TableName - explicitly specifies the table.
     * @param ColumnName This value is valid only when PrivilegeName is ColumnPrivileges, and in this case, the following must be filled in:
Database - explicitly specifies the database instance.
TableName - explicitly specifies the table.
     */
    public void setColumnName(String ColumnName) {
        this.ColumnName = ColumnName;
    }

    /**
     * Get This value is valid only when PrivilegeName is SchemaPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL. 
     * @return SchemaName This value is valid only when PrivilegeName is SchemaPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public String getSchemaName() {
        return this.SchemaName;
    }

    /**
     * Set This value is valid only when PrivilegeName is SchemaPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     * @param SchemaName This value is valid only when PrivilegeName is SchemaPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public void setSchemaName(String SchemaName) {
        this.SchemaName = SchemaName;
    }

    /**
     * Get This value is valid only when PrivilegeName is SequencePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL. 
     * @return SequenceName This value is valid only when PrivilegeName is SequencePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public String getSequenceName() {
        return this.SequenceName;
    }

    /**
     * Set This value is valid only when PrivilegeName is SequencePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     * @param SequenceName This value is valid only when PrivilegeName is SequencePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public void setSequenceName(String SequenceName) {
        this.SequenceName = SequenceName;
    }

    /**
     * Get This value is valid only when PrivilegeName is ProcedurePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL. 
     * @return ProcedureName This value is valid only when PrivilegeName is ProcedurePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public String getProcedureName() {
        return this.ProcedureName;
    }

    /**
     * Set This value is valid only when PrivilegeName is ProcedurePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     * @param ProcedureName This value is valid only when PrivilegeName is ProcedurePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public void setProcedureName(String ProcedureName) {
        this.ProcedureName = ProcedureName;
    }

    /**
     * Get This value is valid only when PrivilegeName is TypePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL. 
     * @return TypeName This value is valid only when PrivilegeName is TypePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public String getTypeName() {
        return this.TypeName;
    }

    /**
     * Set This value is valid only when PrivilegeName is TypePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     * @param TypeName This value is valid only when PrivilegeName is TypePrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public void setTypeName(String TypeName) {
        this.TypeName = TypeName;
    }

    /**
     * Get This value is valid only when PrivilegeName is FunctionPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL. 
     * @return FunctionName This value is valid only when PrivilegeName is FunctionPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public String getFunctionName() {
        return this.FunctionName;
    }

    /**
     * Set This value is valid only when PrivilegeName is FunctionPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     * @param FunctionName This value is valid only when PrivilegeName is FunctionPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public void setFunctionName(String FunctionName) {
        this.FunctionName = FunctionName;
    }

    /**
     * Get This value is valid only when PrivilegeName is ViewPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL. 
     * @return ViewName This value is valid only when PrivilegeName is ViewPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public String getViewName() {
        return this.ViewName;
    }

    /**
     * Set This value is valid only when PrivilegeName is ViewPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     * @param ViewName This value is valid only when PrivilegeName is ViewPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public void setViewName(String ViewName) {
        this.ViewName = ViewName;
    }

    /**
     * Get This value is valid only when PrivilegeName is MatviewPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL. 
     * @return MatviewName This value is valid only when PrivilegeName is MatviewPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public String getMatviewName() {
        return this.MatviewName;
    }

    /**
     * Set This value is valid only when PrivilegeName is MatviewPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     * @param MatviewName This value is valid only when PrivilegeName is MatviewPrivileges, and in this case, the following must be filled in:
Currently required only for PostgreSQL.
     */
    public void setMatviewName(String MatviewName) {
        this.MatviewName = MatviewName;
    }

    public ProductPrivilegeUnit() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProductPrivilegeUnit(ProductPrivilegeUnit source) {
        if (source.PrivilegeName != null) {
            this.PrivilegeName = new String(source.PrivilegeName);
        }
        if (source.Privileges != null) {
            this.Privileges = new String[source.Privileges.length];
            for (int i = 0; i < source.Privileges.length; i++) {
                this.Privileges[i] = new String(source.Privileges[i]);
            }
        }
        if (source.Database != null) {
            this.Database = new String(source.Database);
        }
        if (source.TableName != null) {
            this.TableName = new String(source.TableName);
        }
        if (source.ColumnName != null) {
            this.ColumnName = new String(source.ColumnName);
        }
        if (source.SchemaName != null) {
            this.SchemaName = new String(source.SchemaName);
        }
        if (source.SequenceName != null) {
            this.SequenceName = new String(source.SequenceName);
        }
        if (source.ProcedureName != null) {
            this.ProcedureName = new String(source.ProcedureName);
        }
        if (source.TypeName != null) {
            this.TypeName = new String(source.TypeName);
        }
        if (source.FunctionName != null) {
            this.FunctionName = new String(source.FunctionName);
        }
        if (source.ViewName != null) {
            this.ViewName = new String(source.ViewName);
        }
        if (source.MatviewName != null) {
            this.MatviewName = new String(source.MatviewName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PrivilegeName", this.PrivilegeName);
        this.setParamArraySimple(map, prefix + "Privileges.", this.Privileges);
        this.setParamSimple(map, prefix + "Database", this.Database);
        this.setParamSimple(map, prefix + "TableName", this.TableName);
        this.setParamSimple(map, prefix + "ColumnName", this.ColumnName);
        this.setParamSimple(map, prefix + "SchemaName", this.SchemaName);
        this.setParamSimple(map, prefix + "SequenceName", this.SequenceName);
        this.setParamSimple(map, prefix + "ProcedureName", this.ProcedureName);
        this.setParamSimple(map, prefix + "TypeName", this.TypeName);
        this.setParamSimple(map, prefix + "FunctionName", this.FunctionName);
        this.setParamSimple(map, prefix + "ViewName", this.ViewName);
        this.setParamSimple(map, prefix + "MatviewName", this.MatviewName);

    }
}

