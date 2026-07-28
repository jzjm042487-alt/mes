{
  "Header" : {
    "Code" : "LJPDMXList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front",
    "CertId" : null,
    "Name" : "盘点明细维护列表",
    "FileName" : "LJPDMXList.frm",
    "BizobjectID" : "b60fb81d-a965-fc50-be94-0abf1fd7af4f",
    "Language" : null,
    "Extendable" : false,
    "ID" : "d305e63b-8d21-4e3f-b1c0-58b2da522196",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "4d6d2b48-ee85-4031-abfb-0431c5402d7c",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front",
      "Code" : "LJPDMXList.frm",
      "Name" : "LJPDMXList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b60fb81d-a965-fc50-be94-0abf1fd7af4f"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "d305e63b-8d21-4e3f-b1c0-58b2da522196",
    "CreationDate" : null,
    "Contents" : {
      "module" : {
        "id" : "LJPDMXList",
        "code" : "LJPDMXList",
        "name" : "盘点明细维护列表",
        "caption" : "盘点明细维护列表",
        "type" : "Module",
        "creator" : "song",
        "creationDate" : "2024-06-28T07:05:51.034Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "84f211a7-dd9f-402d-b2fd-88964d9136a4",
          "eapiCode" : "LJPDMXList_frm",
          "eapiName" : "盘点明细维护列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLLJPDSYM/bo-dgmomglljpdsym-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front",
          "variables" : [ ],
          "code" : "LJPDMXList_frm",
          "id" : "c6fa5c38-11d2-4161-bc76-11bc5db5603a",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "primary" : "id",
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "multiLanguage" : false,
                "originalId" : "57d400fa-d1c9-403f-bd34-94a58645be91",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "code" : "ID",
                "label" : "id",
                "id" : "57d400fa-d1c9-403f-bd34-94a58645be91",
                "bindingPath" : "id",
                "bindingField" : "id",
                "name" : "ID"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "bdcb61a1-177a-44d5-8d8b-8885ba16754e",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ParentID",
                "code" : "ParentID",
                "label" : "parentID",
                "id" : "bdcb61a1-177a-44d5-8d8b-8885ba16754e",
                "bindingPath" : "parentID",
                "bindingField" : "parentID",
                "name" : "上级对象主键"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "f861ac6d-baac-4d13-b104-7a7488755fa2",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 1,
                  "name" : "String"
                },
                "path" : "MomDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "id" : "f861ac6d-baac-4d13-b104-7a7488755fa2",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "6cc2afa7-aaba-4a2e-a5ff-5edbd62e33b0",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 256,
                  "name" : "String"
                },
                "path" : "MomCreateEdit_CreatedBy",
                "code" : "MomCreateEdit_CreatedBy",
                "label" : "momCreateEdit_CreatedBy",
                "id" : "6cc2afa7-aaba-4a2e-a5ff-5edbd62e33b0",
                "bindingPath" : "momCreateEdit_CreatedBy",
                "bindingField" : "momCreateEdit_CreatedBy",
                "name" : "创建人"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "1fc52dfb-8d5a-4919-b363-eac0fba08e59",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomCreateEdit_CreatedOn",
                "code" : "MomCreateEdit_CreatedOn",
                "label" : "momCreateEdit_CreatedOn",
                "id" : "1fc52dfb-8d5a-4919-b363-eac0fba08e59",
                "bindingPath" : "momCreateEdit_CreatedOn",
                "bindingField" : "momCreateEdit_CreatedOn",
                "name" : "创建时间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "291978f3-1ed6-48f9-ac19-569fcd99905d",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 256,
                  "name" : "String"
                },
                "path" : "MomCreateEdit_LastChangedBy",
                "code" : "MomCreateEdit_LastChangedBy",
                "label" : "momCreateEdit_LastChangedBy",
                "id" : "291978f3-1ed6-48f9-ac19-569fcd99905d",
                "bindingPath" : "momCreateEdit_LastChangedBy",
                "bindingField" : "momCreateEdit_LastChangedBy",
                "name" : "最后修改人"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "f5721019-ef6b-4467-92ae-42514329f5dc",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomCreateEdit_LastChangedOn",
                "code" : "MomCreateEdit_LastChangedOn",
                "label" : "momCreateEdit_LastChangedOn",
                "id" : "f5721019-ef6b-4467-92ae-42514329f5dc",
                "bindingPath" : "momCreateEdit_LastChangedOn",
                "bindingField" : "momCreateEdit_LastChangedOn",
                "name" : "最后修改时间"
              }, {
                "$type" : "ComplexField",
                "originalId" : "5e16e35a-bb32-464c-84b4-c5eae7aadc34",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momPartId",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "04ff3df0-50e3-4371-8d90-d456c03127f2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomPartId.MomPartId",
                    "code" : "MomPartId",
                    "label" : "momPartId",
                    "id" : "04ff3df0-50e3-4371-8d90-d456c03127f2",
                    "bindingPath" : "momPartId.momPartId",
                    "bindingField" : "momPartId",
                    "name" : "零件ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "e0e03bc4-ef56-4957-8bea-1246a0c7b122",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomPartId.MomPartId_ID",
                    "code" : "ID",
                    "label" : "momPartId_ID",
                    "id" : "e0e03bc4-ef56-4957-8bea-1246a0c7b122",
                    "bindingPath" : "momPartId.momPartId_ID",
                    "bindingField" : "momPartId_MomPartId_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "7d0fce07-689e-434f-90d3-44ca779fb63e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomPartId.MomPartId_Drawing",
                    "code" : "Drawing",
                    "label" : "momPartId_Drawing",
                    "id" : "7d0fce07-689e-434f-90d3-44ca779fb63e",
                    "bindingPath" : "momPartId.momPartId_Drawing",
                    "bindingField" : "momPartId_MomPartId_Drawing",
                    "name" : "图号(零件图)"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "ad7a64d5-a8f9-40e4-b2b1-312c8c504a36",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomPartId.MomPartId_CompCode",
                    "code" : "CompCode",
                    "label" : "momPartId_CompCode",
                    "id" : "ad7a64d5-a8f9-40e4-b2b1-312c8c504a36",
                    "bindingPath" : "momPartId.momPartId_CompCode",
                    "bindingField" : "momPartId_MomPartId_CompCode",
                    "name" : "零件编码"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "67253280-1268-4d08-be41-49900b8169e2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomPartId.MomPartId_CompName",
                    "code" : "CompName",
                    "label" : "momPartId_CompName",
                    "id" : "67253280-1268-4d08-be41-49900b8169e2",
                    "bindingPath" : "momPartId.momPartId_CompName",
                    "bindingField" : "momPartId_MomPartId_CompName",
                    "name" : "零件名称"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "3e56661c-0081-43c3-9ea8-8b9fbbd912c5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomPartId.MomPartId_Qty",
                    "code" : "Qty",
                    "label" : "momPartId_Qty",
                    "id" : "3e56661c-0081-43c3-9ea8-8b9fbbd912c5",
                    "bindingPath" : "momPartId.momPartId_Qty",
                    "bindingField" : "momPartId_MomPartId_Qty",
                    "name" : "数量"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "9419c4ce-4674-44b4-af2a-37148176b8ea",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomPartId.MomPartId_PlmName",
                    "code" : "PlmName",
                    "label" : "momPartId_PlmName",
                    "id" : "9419c4ce-4674-44b4-af2a-37148176b8ea",
                    "bindingPath" : "momPartId.momPartId_PlmName",
                    "bindingField" : "momPartId_MomPartId_PlmName",
                    "name" : "PLM名称(零件类别)"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "f10ece2a-7f2c-4710-91a5-0cbd961c7f63",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomPartId.MomPartId_Mrl",
                    "code" : "Mrl",
                    "label" : "momPartId_Mrl",
                    "id" : "f10ece2a-7f2c-4710-91a5-0cbd961c7f63",
                    "bindingPath" : "momPartId.momPartId_Mrl",
                    "bindingField" : "momPartId_MomPartId_Mrl",
                    "name" : "材料"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "cf6f08c1-01c2-4c66-aca6-a2080d1c089c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomPartId.MomPartId_SingleWeight",
                    "code" : "SingleWeight",
                    "label" : "momPartId_SingleWeight",
                    "id" : "cf6f08c1-01c2-4c66-aca6-a2080d1c089c",
                    "bindingPath" : "momPartId.momPartId_SingleWeight",
                    "bindingField" : "momPartId_MomPartId_SingleWeight",
                    "name" : "单重"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "523fc993-e18c-4ef3-88cc-b863c73d608f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomPartId.MomPartId_RouteLine",
                    "code" : "RouteLine",
                    "label" : "momPartId_RouteLine",
                    "id" : "523fc993-e18c-4ef3-88cc-b863c73d608f",
                    "bindingPath" : "momPartId.momPartId_RouteLine",
                    "bindingField" : "momPartId_MomPartId_RouteLine",
                    "name" : "工艺路线"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "052b436c-6f21-4f1b-bd9a-f666f5ccedd7",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomPartId.MomPartId_SsbjGuid",
                    "code" : "SsbjGuid",
                    "label" : "momPartId_SsbjGuid",
                    "id" : "052b436c-6f21-4f1b-bd9a-f666f5ccedd7",
                    "bindingPath" : "momPartId.momPartId_SsbjGuid",
                    "bindingField" : "momPartId_MomPartId_SsbjGuid",
                    "name" : "所属部件GUID"
                  } ],
                  "entities" : [ ],
                  "displayName" : "零件清单实体",
                  "name" : "DgFgmComponent04ff"
                },
                "path" : "MomPartId",
                "code" : "MomPartId",
                "label" : "momPartId",
                "id" : "5e16e35a-bb32-464c-84b4-c5eae7aadc34",
                "bindingPath" : "momPartId",
                "bindingField" : "momPartId",
                "name" : "零件ID"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "03909eda-7d4d-4186-9055-7602e942a999",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "path" : "MomNumber",
                "code" : "MomNumber",
                "label" : "momNumber",
                "id" : "03909eda-7d4d-4186-9055-7602e942a999",
                "bindingPath" : "momNumber",
                "bindingField" : "momNumber",
                "name" : "盘点数量"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "ce617d08-dc30-4f0e-808a-3d5e2f64d5e7",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "path" : "MomYKNumber",
                "code" : "MomYKNumber",
                "label" : "momYKNumber",
                "id" : "ce617d08-dc30-4f0e-808a-3d5e2f64d5e7",
                "bindingPath" : "momYKNumber",
                "bindingField" : "momYKNumber",
                "name" : "盈亏数"
              }, {
                "$type" : "ComplexField",
                "originalId" : "4249adc2-f284-404b-b52b-d4d858cd2e40",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momEmployee",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "3883377b-8c64-4595-8887-21b0dd738c0c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployee.MomEmployee",
                    "code" : "MomEmployee",
                    "label" : "momEmployee",
                    "id" : "3883377b-8c64-4595-8887-21b0dd738c0c",
                    "bindingPath" : "momEmployee.momEmployee",
                    "bindingField" : "momEmployee",
                    "name" : "操作人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "21844a76-9280-46ae-bf1f-ce20eb494661",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployee.MomEmployee_ID",
                    "code" : "ID",
                    "label" : "momEmployee_ID",
                    "id" : "21844a76-9280-46ae-bf1f-ce20eb494661",
                    "bindingPath" : "momEmployee.momEmployee_ID",
                    "bindingField" : "momEmployee_MomEmployee_ID",
                    "name" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "00e581ab-dbdc-4849-b052-aeffab142364",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployee.MomEmployee_Code",
                    "code" : "Code",
                    "label" : "momEmployee_Code",
                    "id" : "00e581ab-dbdc-4849-b052-aeffab142364",
                    "bindingPath" : "momEmployee.momEmployee_Code",
                    "bindingField" : "momEmployee_MomEmployee_Code",
                    "name" : "编号"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "5961c0d0-0594-4baa-8332-68b33b2a35c0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployee.MomEmployee_Name",
                    "code" : "Name",
                    "label" : "momEmployee_Name",
                    "id" : "5961c0d0-0594-4baa-8332-68b33b2a35c0",
                    "bindingPath" : "momEmployee.momEmployee_Name",
                    "bindingField" : "momEmployee_MomEmployee_Name",
                    "name" : "名称"
                  } ],
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUser3883"
                },
                "path" : "MomEmployee",
                "code" : "MomEmployee",
                "label" : "momEmployee",
                "id" : "4249adc2-f284-404b-b52b-d4d858cd2e40",
                "bindingPath" : "momEmployee",
                "bindingField" : "momEmployee",
                "name" : "操作人"
              }, {
                "$type" : "ComplexField",
                "originalId" : "725ca297-a5ef-4364-a255-970949f35f1e",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momBBId",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "a33451a6-056f-424a-89cb-321166f2049c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId",
                    "code" : "MomBBId",
                    "label" : "momBBId",
                    "id" : "a33451a6-056f-424a-89cb-321166f2049c",
                    "bindingPath" : "momBBId.momBBId",
                    "bindingField" : "momBBId",
                    "name" : "报表ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "34bf440f-aaac-4443-928c-109ea7cc53d0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_ID",
                    "code" : "ID",
                    "label" : "momBBId_ID",
                    "id" : "34bf440f-aaac-4443-928c-109ea7cc53d0",
                    "bindingPath" : "momBBId.momBBId_ID",
                    "bindingField" : "momBBId_MomBBId_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "1cc0188d-1b7e-4867-9482-56f493fcf315",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomWarehouseId",
                    "code" : "MomWarehouseId",
                    "label" : "momBBId_MomWarehouseId",
                    "id" : "1cc0188d-1b7e-4867-9482-56f493fcf315",
                    "bindingPath" : "momBBId.momBBId_MomWarehouseId",
                    "bindingField" : "momBBId_MomBBId_MomWarehouseId",
                    "name" : "仓库id"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "8e6e5551-2695-494b-bbb6-cb0e0a4e2dc1",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomReservoirArea",
                    "code" : "MomReservoirArea",
                    "label" : "momBBId_MomReservoirArea",
                    "id" : "8e6e5551-2695-494b-bbb6-cb0e0a4e2dc1",
                    "bindingPath" : "momBBId.momBBId_MomReservoirArea",
                    "bindingField" : "momBBId_MomBBId_MomReservoirArea",
                    "name" : "库区id"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "849b4177-5e92-4624-bfc9-a594fcf2526e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "label" : "momBBId_MomGoodsAllocation",
                    "id" : "849b4177-5e92-4624-bfc9-a594fcf2526e",
                    "bindingPath" : "momBBId.momBBId_MomGoodsAllocation",
                    "bindingField" : "momBBId_MomBBId_MomGoodsAllocation",
                    "name" : "入库货位"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "ae8b5f6d-49e6-49a0-bbf5-27f72bb5ecb8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomProductionPlan",
                    "code" : "MomProductionPlan",
                    "label" : "momBBId_MomProductionPlan",
                    "id" : "ae8b5f6d-49e6-49a0-bbf5-27f72bb5ecb8",
                    "bindingPath" : "momBBId.momBBId_MomProductionPlan",
                    "bindingField" : "momBBId_MomBBId_MomProductionPlan",
                    "name" : "生产计划id"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "1324e83d-ae06-42f8-8a21-0ae2b25f00f0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 360,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomPartList",
                    "code" : "MomPartList",
                    "label" : "momBBId_MomPartList",
                    "id" : "1324e83d-ae06-42f8-8a21-0ae2b25f00f0",
                    "bindingPath" : "momBBId.momBBId_MomPartList",
                    "bindingField" : "momBBId_MomBBId_MomPartList",
                    "name" : "零件清单id"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "4de2f26b-370a-42a8-97a4-a61128615e4e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomBoxNo",
                    "code" : "MomBoxNo",
                    "label" : "momBBId_MomBoxNo",
                    "id" : "4de2f26b-370a-42a8-97a4-a61128615e4e",
                    "bindingPath" : "momBBId.momBBId_MomBoxNo",
                    "bindingField" : "momBBId_MomBBId_MomBoxNo",
                    "name" : "箱号"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "be890352-3f0d-481b-bdb2-5d1707048022",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "path" : "MomBBId.MomBBId_CurrentInventory",
                    "code" : "CurrentInventory",
                    "label" : "momBBId_CurrentInventory",
                    "id" : "be890352-3f0d-481b-bdb2-5d1707048022",
                    "bindingPath" : "momBBId.momBBId_CurrentInventory",
                    "bindingField" : "momBBId_MomBBId_CurrentInventory",
                    "name" : "当前·库存"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "69cddfd6-d7b0-4489-84e7-caa613022c1b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomJobNumber",
                    "code" : "MomJobNumber",
                    "label" : "momBBId_MomJobNumber",
                    "id" : "69cddfd6-d7b0-4489-84e7-caa613022c1b",
                    "bindingPath" : "momBBId.momBBId_MomJobNumber",
                    "bindingField" : "momBBId_MomBBId_MomJobNumber",
                    "name" : "工号"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "54dfdcc9-d8c0-4d78-8501-2deb604319b9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomPartDrawingNo",
                    "code" : "MomPartDrawingNo",
                    "label" : "momBBId_MomPartDrawingNo",
                    "id" : "54dfdcc9-d8c0-4d78-8501-2deb604319b9",
                    "bindingPath" : "momBBId.momBBId_MomPartDrawingNo",
                    "bindingField" : "momBBId_MomBBId_MomPartDrawingNo",
                    "name" : "部件图号"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "1ec54374-fd08-4809-84b8-5226709a1fa3",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomBJGUID",
                    "code" : "MomBJGUID",
                    "label" : "momBBId_MomBJGUID",
                    "id" : "1ec54374-fd08-4809-84b8-5226709a1fa3",
                    "bindingPath" : "momBBId.momBBId_MomBJGUID",
                    "bindingField" : "momBBId_MomBBId_MomBJGUID",
                    "name" : "部件guid"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "42c50142-168f-4098-a1f7-d953a1e72347",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomMaterialCode",
                    "code" : "MomMaterialCode",
                    "label" : "momBBId_MomMaterialCode",
                    "id" : "42c50142-168f-4098-a1f7-d953a1e72347",
                    "bindingPath" : "momBBId.momBBId_MomMaterialCode",
                    "bindingField" : "momBBId_MomBBId_MomMaterialCode",
                    "name" : "物料编码"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "cfa83ad1-c16f-42cc-8df5-069efaf1366e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomMaterialId",
                    "code" : "MomMaterialId",
                    "label" : "momBBId_MomMaterialId",
                    "id" : "cfa83ad1-c16f-42cc-8df5-069efaf1366e",
                    "bindingPath" : "momBBId.momBBId_MomMaterialId",
                    "bindingField" : "momBBId_MomBBId_MomMaterialId",
                    "name" : "物料ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "a798b4de-665f-439d-9f7c-2dc511d1c20d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName(MomWarehouseId)",
                    "label" : "momBBId_MomWarehouseId_MomWarehouseName",
                    "id" : "a798b4de-665f-439d-9f7c-2dc511d1c20d",
                    "bindingPath" : "momBBId.momBBId_MomWarehouseId_MomWarehouseName",
                    "bindingField" : "momBBId_MomBBId_MomWarehouseId_MomWarehouseName",
                    "name" : "仓库名称"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "9fbb9f5d-8e16-4f15-b004-bdbe9b2f9b36",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName(MomReservoirArea)",
                    "label" : "momBBId_MomReservoirArea_MomReservoirAreaName",
                    "id" : "9fbb9f5d-8e16-4f15-b004-bdbe9b2f9b36",
                    "bindingPath" : "momBBId.momBBId_MomReservoirArea_MomReservoirAreaName",
                    "bindingField" : "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName",
                    "name" : "库区名称"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "a3a5a128-9f17-459c-b84a-7666b0411cba",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomBBId.MomBBId_MomGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation(MomGoodsAllocation)",
                    "label" : "momBBId_MomGoodsAllocation_MomGoodsAllocation",
                    "id" : "a3a5a128-9f17-459c-b84a-7666b0411cba",
                    "bindingPath" : "momBBId.momBBId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation",
                    "name" : "货位"
                  } ],
                  "entities" : [ ],
                  "displayName" : "零件出入库报表",
                  "name" : "DGMOMGLSYMLJCRKBBA334"
                },
                "path" : "MomBBId",
                "code" : "MomBBId",
                "label" : "momBBId",
                "id" : "725ca297-a5ef-4364-a255-970949f35f1e",
                "bindingPath" : "momBBId",
                "bindingField" : "momBBId",
                "name" : "报表ID"
              } ],
              "entities" : [ ],
              "displayName" : "零件盘点明细",
              "name" : "DGMOMGLLJPDSYMMX"
            },
            "code" : "DGMOMGLLJPDSYMMX",
            "label" : "dgmomglljpdsymmxs",
            "id" : "ba8e42f6-19da-484c-b06b-c0828fc49b6c",
            "name" : "零件盘点明细"
          } ],
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/LJPDMXList_frm",
          "name" : "盘点明细维护列表_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "LJPDMXList_state_machine",
          "name" : "盘点明细维护列表_frm",
          "uri" : "d895ea28-4f37-40bb-b48e-ee832ef16d30",
          "code" : "LJPDMXList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件盘点明细",
          "fields" : [ ],
          "stateMachine" : "LJPDMXList_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "code" : "Load1",
            "name" : "加载列表数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "[{\"filterField\":\"ParentID\",\"value\":\"{UISTATE~/#{root-component}/mainid}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":0,\"compare\":0,\"expresstype\":0}]",
              "defaultValue" : null
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Load",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Save",
              "defaultValue" : null
            }, {
              "name" : "commandName",
              "shownName" : "保存后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "保存成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Save",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            }, {
              "name" : "loadCmdName",
              "shownName" : "取消后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "ifSave",
              "shownName" : "是否保存",
              "value" : "{STATEMACHINE~/renderStates/canEdit}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c85b7dba-04fc-4f41-8600-1ee7dd854760",
            "code" : "toolBarItemClick",
            "name" : "保存点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0ee9daa8-8ed4-4866-8e60-4b22ac1ce4f9",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8dbaecdf-ad12-40bb-89f6-e7b646a106b3",
            "code" : "componentOnInit",
            "name" : "组件初始化事件",
            "params" : [ ],
            "handlerName" : "componentOnInit",
            "cmpId" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "063c1939-a725-42c9-885f-63468380e442",
            "code" : "toolBarItemClick2",
            "name" : "结束盘点点击事件2",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4487bada-2266-4264-b7f6-76a36df15ade",
            "code" : "toolBarItemClick3",
            "name" : "编辑点击事件3",
            "params" : [ ],
            "handlerName" : "toolBarItemClick3",
            "cmpId" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ {
            "id" : "1d172534-060c-450e-bcbb-fff28070001a",
            "code" : "mainid",
            "name" : "mainid",
            "type" : "String",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "零件盘点明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "7d0fce07-689e-434f-90d3-44ca779fb63e",
            "fieldName" : "momPartId_MomPartId_Drawing",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "ad7a64d5-a8f9-40e4-b2b1-312c8c504a36",
            "fieldName" : "momPartId_MomPartId_CompCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "67253280-1268-4d08-be41-49900b8169e2",
            "fieldName" : "momPartId_MomPartId_CompName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f10ece2a-7f2c-4710-91a5-0cbd961c7f63",
            "fieldName" : "momPartId_MomPartId_Mrl",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "cf6f08c1-01c2-4c66-aca6-a2080d1c089c",
            "fieldName" : "momPartId_MomPartId_SingleWeight",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "5961c0d0-0594-4baa-8332-68b33b2a35c0",
            "fieldName" : "momEmployee_MomEmployee_Name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "操作人",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "4de2f26b-370a-42a8-97a4-a61128615e4e",
            "fieldName" : "momBBId_MomBBId_MomBoxNo",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "be890352-3f0d-481b-bdb2-5d1707048022",
            "fieldName" : "momBBId_MomBBId_CurrentInventory",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true,
              "name" : "当前库存"
            }
          }, {
            "type" : "Form",
            "id" : "a798b4de-665f-439d-9f7c-2dc511d1c20d",
            "fieldName" : "momBBId_MomBBId_MomWarehouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "9fbb9f5d-8e16-4f15-b004-bdbe9b2f9b36",
            "fieldName" : "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "a3a5a128-9f17-459c-b84a-7666b0411cba",
            "fieldName" : "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "03909eda-7d4d-4186-9055-7602e942a999",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "ce617d08-dc30-4f0e-808a-3d5e2f64d5e7",
            "fieldName" : "momYKNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "69cddfd6-d7b0-4489-84e7-caa613022c1b",
            "fieldName" : "momBBId_MomBBId_MomJobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "54dfdcc9-d8c0-4d78-8501-2deb604319b9",
            "fieldName" : "momBBId_MomBBId_MomPartDrawingNo",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "Load1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : true,
            "pageSize" : 20,
            "pageList" : "10,20,30,50,100"
          },
          "enableValidation" : true,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "componentOnInit",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist"
            },
            "size" : null,
            "contents" : [ {
              "id" : "page-header",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-header"
              },
              "size" : null,
              "contents" : [ {
                "id" : "header-nav",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-page-header-base"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "header-title-container",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-title"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "page-header-title",
                    "type" : "HtmlTemplate",
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'盘点明细维护列表'}}</h4>"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
                }, {
                  "id" : "page-header-toolbar",
                  "type" : "ToolBar",
                  "appearance" : {
                    "class" : "col-7 f-toolbar"
                  },
                  "size" : null,
                  "items" : [ {
                    "id" : "button-add",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canAdd']",
                    "text" : "新增",
                    "visible" : false,
                    "click" : "Add1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "toolBarItemClick3",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "text" : "保存",
                    "visible" : true,
                    "click" : "toolBarItemClick",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "text" : "取消",
                    "visible" : true,
                    "click" : "Cancel1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : false,
                    "click" : "Remove1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "toolBarItem-z6w9",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "text" : "结束盘点",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick2",
                    "usageMode" : "button",
                    "modalConfig" : null
                  } ],
                  "visible" : true,
                  "buttonSize" : "default",
                  "popDirection" : "default"
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "isLikeCardContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false
            }, {
              "id" : "page-main",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
          } ],
          "appearance" : null,
          "visible" : true,
          "afterViewInit" : null
        }, {
          "id" : "data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "",
          "contents" : [ {
            "id" : "data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-managelist"
            },
            "size" : null,
            "mainTitle" : "",
            "subTitle" : "",
            "headerClass" : "",
            "titleClass" : "",
            "extendedHeaderAreaClass" : "",
            "toolbarClass" : "",
            "extendedAreaClass" : "",
            "contentTemplateClass" : "",
            "fill" : true,
            "expanded" : true,
            "enableMaximize" : true,
            "enableAccordion" : "true",
            "accordionMode" : "default",
            "showHeader" : false,
            "headerTemplate" : "",
            "titleTemplate" : "",
            "extendedHeaderAreaTemplate" : "",
            "toolbarTemplate" : "",
            "extendedAreaTemplate" : "",
            "contents" : [ {
              "id" : "dataGrid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dgmomglljpdsymmxs",
              "fields" : [ {
                "id" : "momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_t8jj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momBBId.momBBId_MomWarehouseId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBBId_MomBBId_MomWarehouseId_MomWarehouseName",
                  "field" : "a798b4de-665f-439d-9f7c-2dc511d1c20d",
                  "fullPath" : "MomBBId.MomBBId_MomWarehouseId_MomWarehouseName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_os55",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "仓库名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBBId_MomBBId_MomWarehouseId_MomWarehouseName",
                    "field" : "a798b4de-665f-439d-9f7c-2dc511d1c20d"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 100,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momBBId.momBBId_MomWarehouseId_MomWarehouseName",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_iobe",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "captionTemplate" : null,
                "dataField" : "momBBId.momBBId_MomReservoirArea_MomReservoirAreaName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName",
                  "field" : "9fbb9f5d-8e16-4f15-b004-bdbe9b2f9b36",
                  "fullPath" : "MomBBId.MomBBId_MomReservoirArea_MomReservoirAreaName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_xz3n",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "库区名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName",
                    "field" : "9fbb9f5d-8e16-4f15-b004-bdbe9b2f9b36"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momBBId.momBBId_MomReservoirArea_MomReservoirAreaName",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_tdyr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momBBId.momBBId_MomGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "a3a5a128-9f17-459c-b84a-7666b0411cba",
                  "fullPath" : "MomBBId.MomBBId_MomGoodsAllocation_MomGoodsAllocation"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_wl6m",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "货位",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "a3a5a128-9f17-459c-b84a-7666b0411cba"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momBBId.momBBId_MomGoodsAllocation_MomGoodsAllocation",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momBBId_MomBBId_MomJobNumber_69cddfd6_yfgg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBBId_MomBBId_MomJobNumber",
                  "field" : "69cddfd6-d7b0-4489-84e7-caa613022c1b",
                  "fullPath" : "MomBBId.MomBBId_MomJobNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momBBId.momBBId_MomJobNumber",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBBId_MomBBId_MomJobNumber_69cddfd6_8xt2",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "工号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBBId_MomBBId_MomJobNumber",
                    "field" : "69cddfd6-d7b0-4489-84e7-caa613022c1b",
                    "fullPath" : "MomBBId.MomBBId_MomJobNumber"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 100,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momBBId.momBBId_MomJobNumber",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_8v4x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBBId_MomBBId_MomPartDrawingNo",
                  "field" : "54dfdcc9-d8c0-4d78-8501-2deb604319b9",
                  "fullPath" : "MomBBId.MomBBId_MomPartDrawingNo"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momBBId.momBBId_MomPartDrawingNo",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_ub0s",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "部件图号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBBId_MomBBId_MomPartDrawingNo",
                    "field" : "54dfdcc9-d8c0-4d78-8501-2deb604319b9",
                    "fullPath" : "MomBBId.MomBBId_MomPartDrawingNo"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 100,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momBBId.momBBId_MomPartDrawingNo",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momPartId_MomPartId_Drawing_7d0fce07_kcdj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "图号(零件图)",
                "captionTemplate" : null,
                "dataField" : "momPartId.momPartId_Drawing",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartId_MomPartId_Drawing",
                  "field" : "7d0fce07-689e-434f-90d3-44ca779fb63e",
                  "fullPath" : "MomPartId.MomPartId_Drawing"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartId_MomPartId_Drawing_7d0fce07_t2qv",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "图号(零件图)",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartId_MomPartId_Drawing",
                    "field" : "7d0fce07-689e-434f-90d3-44ca779fb63e"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 255,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momPartId.momPartId_Drawing",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momPartId_MomPartId_CompCode_ad7a64d5_a9ry",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件编码",
                "captionTemplate" : null,
                "dataField" : "momPartId.momPartId_CompCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartId_MomPartId_CompCode",
                  "field" : "ad7a64d5-a8f9-40e4-b2b1-312c8c504a36",
                  "fullPath" : "MomPartId.MomPartId_CompCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartId_MomPartId_CompCode_ad7a64d5_7nqw",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartId_MomPartId_CompCode",
                    "field" : "ad7a64d5-a8f9-40e4-b2b1-312c8c504a36"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 255,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momPartId.momPartId_CompCode",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momPartId_MomPartId_CompName_67253280_pbsc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "captionTemplate" : null,
                "dataField" : "momPartId.momPartId_CompName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartId_MomPartId_CompName",
                  "field" : "67253280-1268-4d08-be41-49900b8169e2",
                  "fullPath" : "MomPartId.MomPartId_CompName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartId_MomPartId_CompName_67253280_3l2w",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartId_MomPartId_CompName",
                    "field" : "67253280-1268-4d08-be41-49900b8169e2"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 255,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momPartId.momPartId_CompName",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momPartId_MomPartId_Mrl_f10ece2a_z5b2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材料",
                "captionTemplate" : null,
                "dataField" : "momPartId.momPartId_Mrl",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartId_MomPartId_Mrl",
                  "field" : "f10ece2a-7f2c-4710-91a5-0cbd961c7f63",
                  "fullPath" : "MomPartId.MomPartId_Mrl"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartId_MomPartId_Mrl_f10ece2a_wuqc",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "材料",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartId_MomPartId_Mrl",
                    "field" : "f10ece2a-7f2c-4710-91a5-0cbd961c7f63"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 255,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momPartId.momPartId_Mrl",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momPartId_MomPartId_SingleWeight_cf6f08c1_pwxh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单重",
                "captionTemplate" : null,
                "dataField" : "momPartId.momPartId_SingleWeight",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartId_MomPartId_SingleWeight",
                  "field" : "cf6f08c1-01c2-4c66-aca6-a2080d1c089c",
                  "fullPath" : "MomPartId.MomPartId_SingleWeight"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartId_MomPartId_SingleWeight_cf6f08c1_id6f",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "单重",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartId_MomPartId_SingleWeight",
                    "field" : "cf6f08c1-01c2-4c66-aca6-a2080d1c089c"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 255,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momPartId.momPartId_SingleWeight",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momBBId_MomBBId_CurrentInventory_be890352_jknr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "当前库存",
                "captionTemplate" : null,
                "dataField" : "momBBId.momBBId_CurrentInventory",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBBId_MomBBId_CurrentInventory",
                  "field" : "be890352-3f0d-481b-bdb2-5d1707048022",
                  "fullPath" : "MomBBId.MomBBId_CurrentInventory"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momBBId_MomBBId_CurrentInventory_be890352_1vz8",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "当前库存",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBBId_MomBBId_CurrentInventory",
                    "field" : "be890352-3f0d-481b-bdb2-5d1707048022"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : null,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "momBBId.momBBId_CurrentInventory",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momNumber_03909eda_kb6i",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "03909eda-7d4d-4186-9055-7602e942a999",
                  "fullPath" : "MomNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momNumber",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momNumber_03909eda_qc68",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "盘点数量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNumber",
                    "field" : "03909eda-7d4d-4186-9055-7602e942a999",
                    "fullPath" : "MomNumber"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : null,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momNumber",
                  "readonly" : false
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momYKNumber_ce617d08_y5ta",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盈亏数",
                "binding" : {
                  "type" : "Form",
                  "path" : "momYKNumber",
                  "field" : "ce617d08-dc30-4f0e-808a-3d5e2f64d5e7",
                  "fullPath" : "MomYKNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momYKNumber",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momYKNumber_ce617d08_7jhw",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "盈亏数",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momYKNumber",
                    "field" : "ce617d08-dc30-4f0e-808a-3d5e2f64d5e7",
                    "fullPath" : "MomYKNumber"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : null,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momYKNumber",
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momEmployee_MomEmployee_Name_5961c0d0_orcj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "操作人",
                "captionTemplate" : null,
                "dataField" : "momEmployee.momEmployee_Name",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployee_MomEmployee_Name",
                  "field" : "5961c0d0-0594-4baa-8332-68b33b2a35c0",
                  "fullPath" : "MomEmployee.MomEmployee_Name"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momEmployee_MomEmployee_Name_5961c0d0_u1gz",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "操作人",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momEmployee_MomEmployee_Name",
                    "field" : "5961c0d0-0594-4baa-8332-68b33b2a35c0"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 36,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momEmployee.momEmployee_Name",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momBBId_MomBBId_MomBoxNo_4de2f26b_6kk2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "箱号",
                "captionTemplate" : null,
                "dataField" : "momBBId.momBBId_MomBoxNo",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBBId_MomBBId_MomBoxNo",
                  "field" : "4de2f26b-370a-42a8-97a4-a61128615e4e",
                  "fullPath" : "MomBBId.MomBBId_MomBoxNo"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momBBId_MomBBId_MomBoxNo_4de2f26b_mss0",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "箱号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBBId_MomBBId_MomBoxNo",
                    "field" : "4de2f26b-370a-42a8-97a4-a61128615e4e"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 36,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momBBId.momBBId_MomBoxNo",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : false,
              "selectable" : null,
              "showCheckbox" : false,
              "showAllCheckbox" : false,
              "checkOnSelect" : false,
              "selectOnCheck" : false,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "onSelectionChange" : "",
              "fieldEditable" : true,
              "appendRow" : null,
              "disable" : false,
              "fitColumns" : true,
              "autoFitColumns" : false,
              "pageChange" : "ChangePage1",
              "pageSizeChanged" : "ChangePage1",
              "styler" : "",
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "showLineNumber" : false,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "showFooter" : false,
              "footerTemplate" : "",
              "footerDataFrom" : "client",
              "footerDataCommand" : null,
              "enableFilterRow" : false,
              "remoteFilter" : false,
              "showFilterBar" : false,
              "useControlPanel" : false,
              "autoHeight" : false,
              "showSelectedList" : false,
              "selectedItemFormatter" : null,
              "lineNumberWidth" : 36,
              "enableMorePageSelect" : false,
              "editable" : "viewModel.stateMachine['editable']",
              "pagination" : true,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : false,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "footerHeight" : 29,
              "filterType" : "none",
              "enableSmartFilter" : false,
              "lineNumberTitle" : "",
              "rowClick" : null,
              "headerWrap" : false,
              "emptyTemplate" : null,
              "emptyDataHeight" : 36,
              "maxHeight" : 300,
              "rowHeight" : 30,
              "enableHighlightCell" : false,
              "enableEditCellStyle" : false,
              "showRowGroupPanel" : false,
              "enableDragColumn" : false,
              "groupSummaryPosition" : "groupFooterRow",
              "clearSelectionsWhenDataIsEmpty" : true,
              "keepSelect" : true,
              "enableEditByCard" : "none",
              "visible" : true,
              "showGotoInput" : false,
              "scrollBarShowMode" : "auto",
              "showScrollArrow" : false,
              "footerPosition" : "bottom",
              "footerStyler" : null,
              "selectOnEditing" : false,
              "selectionMode" : "default",
              "enableContextMenu" : false,
              "disableGroupOnEditing" : true,
              "enableSimpleMode" : false,
              "enableScheme" : false,
              "beforeEdit" : null,
              "nowrap" : true,
              "mergeCell" : false,
              "remoteSort" : false,
              "columnSorted" : null,
              "enableHeaderGroup" : false,
              "headerGroup" : null,
              "AutoColumnWidthUseDblclick" : true,
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20
            } ],
            "visible" : true,
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            }
          } ],
          "visible" : true,
          "afterViewInit" : null
        } ],
        "webcmds" : [ {
          "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "EditableListController.webcmd",
          "refedHandlers" : [ {
            "host" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "handler" : "Load"
          }, {
            "host" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "handler" : "Add"
          }, {
            "host" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "handler" : "Edit"
          }, {
            "host" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "handler" : "Save"
          }, {
            "host" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "handler" : "Cancel"
          }, {
            "host" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "handler" : "Remove"
          }, {
            "host" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "handler" : "ChangePage"
          }, {
            "host" : "0ee9daa8-8ed4-4866-8e60-4b22ac1ce4f9",
            "handler" : "Close"
          } ],
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLLJPDSYM/bo-dgmomglljpdsym-front/metadata/components",
          "name" : "LJPDMXList_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "c85b7dba-04fc-4f41-8600-1ee7dd854760",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "8dbaecdf-ad12-40bb-89f6-e7b646a106b3",
            "handler" : "componentOnInit"
          }, {
            "host" : "063c1939-a725-42c9-885f-63468380e442",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "4487bada-2266-4264-b7f6-76a36df15ade",
            "handler" : "toolBarItemClick3"
          } ],
          "code" : "LJPDMXList_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglljpdsym-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "saveclick",
            "name" : "点击保存",
            "event" : "click",
            "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-save",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "ce617d08-dc30-4f0e-808a-3d5e2f64d5e7",
          "expression" : [ {
            "id" : "ce617d08-dc30-4f0e-808a-3d5e2f64d5e7_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DGMOMGLLJPDSYMMX.momNumber-DGMOMGLLJPDSYMMX.momBBId.momBBId_CurrentInventory\",\"sexpr\":\"\"}"
          } ]
        } ],
        "metadataId" : "d305e63b-8d21-4e3f-b1c0-58b2da522196",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "button-add",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
                "label" : "Add1",
                "name" : "新增一条数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Create",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-edit",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "4487bada-2266-4264-b7f6-76a36df15ade",
                "label" : "toolBarItemClick3",
                "name" : "编辑点击事件3",
                "handlerName" : "toolBarItemClick3",
                "params" : [ ],
                "cmpId" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
                "label" : "LJPDMXList_frm_Controller",
                "name" : "盘点明细维护列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-save",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "c85b7dba-04fc-4f41-8600-1ee7dd854760",
                "label" : "toolBarItemClick",
                "name" : "保存点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
                "label" : "LJPDMXList_frm_Controller",
                "name" : "盘点明细维护列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-cancel",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
                "label" : "Cancel1",
                "name" : "取消变更",
                "handlerName" : "Cancel",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel",
                  "defaultValue" : null
                }, {
                  "name" : "loadCmdName",
                  "shownName" : "取消后回调方法",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "loadCmdFrameId",
                  "shownName" : "目标组件",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-delete",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
                "label" : "Remove1",
                "name" : "删除当前数据",
                "handlerName" : "Remove",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "ifSave",
                  "shownName" : "是否保存",
                  "value" : "{STATEMACHINE~/renderStates/canEdit}",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-z6w9",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "063c1939-a725-42c9-885f-63468380e442",
                "label" : "toolBarItemClick2",
                "name" : "结束盘点点击事件2",
                "handlerName" : "toolBarItemClick2",
                "params" : [ ],
                "cmpId" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
                "label" : "LJPDMXList_frm_Controller",
                "name" : "盘点明细维护列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "root-component",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onInit",
                "name" : "初始化事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "8dbaecdf-ad12-40bb-89f6-e7b646a106b3",
                "label" : "componentOnInit",
                "name" : "组件初始化事件",
                "handlerName" : "componentOnInit",
                "params" : [ ],
                "cmpId" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6ee9a968-7bc7-4a58-88d7-b3d91bf38f70",
                "label" : "LJPDMXList_frm_Controller",
                "name" : "盘点明细维护列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "pageChange",
                "name" : "切换页码事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Load1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageSizeChanged",
                "name" : "分页条数变化事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Load1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
              }
            } ]
          }
        } ]
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : true
      }
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLLJPDSYM/bo-dgmomglljpdsym-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}