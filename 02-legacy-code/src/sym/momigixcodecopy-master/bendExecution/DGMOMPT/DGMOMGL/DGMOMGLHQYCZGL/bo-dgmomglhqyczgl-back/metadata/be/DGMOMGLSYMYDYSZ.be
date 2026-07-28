{
  "Header" : {
    "Code" : "DGMOMGLSYMYDYSZ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
    "CertId" : null,
    "Name" : "硬度原始值",
    "FileName" : "DGMOMGLSYMYDYSZ.be",
    "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b",
    "Language" : null,
    "Extendable" : false,
    "ID" : "801c90c1-0a8d-44d3-b289-359aba02cb95",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonUdt",
      "Code" : "UpdateInformation",
      "Name" : "更新信息",
      "Type" : "UnifiedDataType",
      "BizobjectID" : "CommonUdt"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "fffe22d5-f1ce-43d5-be98-e8fb5d4164d5",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
      "Code" : "DGMOMGLHQYCZGL",
      "Name" : "材质管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "21226eaf-e246-4785-a678-ba36692d58c9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
      "Code" : "DGMOMGLSYMYDYSZ.be",
      "Name" : "DGMOMGLSYMYDYSZ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b"
    }
  } ],
  "Content" : {
    "ID" : "801c90c1-0a8d-44d3-b289-359aba02cb95",
    "Code" : "DGMOMGLSYMYDYSZ",
    "Name" : "硬度原始值",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "29f95be7-109a-4fcc-a0a4-121e4a016585"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "5923f579-e811-47e1-b233-f143682e4024",
      "Code" : "DGMOMGLSYMYDYSZ",
      "Name" : "硬度原始值",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLSYMYDYSZ.DGMOMGLSYMYDYSZ",
      "ContainElements" : [ {
        "ID" : "baf89506-17a3-42d9-8ceb-0c4d43404371",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "d7f6e910-8c2c-4c3d-88d1-0a9455e1f064",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "29f95be7-109a-4fcc-a0a4-121e4a016585",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "736dbca6-c1df-4394-ac8e-868fd21cc48a",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "98ba7e50-1d17-44ba-89de-7f5774e02dd7",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "1ba1f837-dde4-4f68-89de-f32b272d6788",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "50ee4d8c-8b38-4a77-a8a1-9c13a15ae849",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "00174d2c-fe04-4384-9123-7ef3b11f618e",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "7565988e-c863-4f4c-8bcb-a81c8d958186",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "9788d83e-5728-4a76-88f6-a22a87ef4423",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "dbccfd68-480d-4c56-af6b-1d16803c6da4",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "d6aec7d3-d350-44fa-bb2c-441962913f7c",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e4c06362-ef0d-4505-8d1f-527be0bed944",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "1ba1f837-dde4-4f68-89de-f32b272d6788" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "9788d83e-5728-4a76-88f6-a22a87ef4423" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "d6aec7d3-d350-44fa-bb2c-441962913f7c" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "00174d2c-fe04-4384-9123-7ef3b11f618e" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "13b2d4a6-54bf-4ae4-a249-2f4e4393a224",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "700f16b3-4661-4248-9ff4-59e1da2188a8",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "0ddb1718-59e3-49f5-8eff-e7935979b5a9",
        "LabelID" : "MomCZGLID",
        "ChildAssociations" : [ {
          "ID" : "58de866a-bcca-436a-9236-9125ba4378a8",
          "RefElementCollection" : [ {
            "ID" : "5a620be5-3899-4c53-a75e-3c946e10c29e",
            "LabelID" : "MomCZGLID_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "ce9bf35e-2bcd-450d-b337-1aa3455ca029",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "b75987d7-2730-45b8-8208-9dd3dff91298",
            "EnableRtrim" : true
          }, {
            "ID" : "2f460e49-5aa0-4b27-8de5-50f21e97b0f6",
            "LabelID" : "MomCZGLID_MomMaterialQuality",
            "ChildAssociations" : [ ],
            "ColumnID" : "4c030e77-1429-499c-b329-2f80e020a307",
            "Code" : "MomMaterialQuality",
            "Name" : "材质",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "f4069653-b16a-4bbf-a1a5-84e11c011be9",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "fffe22d5-f1ce-43d5-be98-e8fb5d4164d5",
          "RefModelName" : "材质管理",
          "RefModelCode" : "DGMOMGLHQYCZGL",
          "RefObjectID" : "b1b003da-a48f-4b75-9508-0f5a8e426b9c",
          "RefObjectCode" : "DGMOMGLHQYCZGL",
          "RefObjectName" : "材质管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "b75987d7-2730-45b8-8208-9dd3dff91298",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "0ddb1718-59e3-49f5-8eff-e7935979b5a9",
            "TargetElementDisplay" : "材质管理ID"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLHQYCZGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL"
          }
        } ],
        "ColumnID" : "c439a409-9442-46c2-a3f9-23205524455b",
        "Code" : "MomCZGLID",
        "Name" : "材质管理ID",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "87e1480d-68ad-4245-9f81-8b7025bda71f",
        "LabelID" : "MomOutsideDiameter",
        "ChildAssociations" : [ ],
        "ColumnID" : "5e33949c-39e1-4111-a7d4-52dfc8eaef42",
        "Code" : "MomOutsideDiameter",
        "Name" : "外径",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "1ed320a4-76f6-4fb0-b493-ad9d9ac209b1",
        "LabelID" : "MomWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "5b474305-198a-492c-849d-5f5e62fe89a8",
        "Code" : "MomWallThickness",
        "Name" : "壁厚",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "4814030d-7f9f-4a01-aa32-58e8f7da9423",
        "LabelID" : "MomJobNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "9d26014f-97cc-449b-ac02-641bdbd3bc15",
        "Code" : "MomJobNumber",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b39e9f8d-9fc3-43d2-8580-8c14dc2d7009",
        "LabelID" : "MomHardnessBc",
        "ChildAssociations" : [ ],
        "ColumnID" : "3093a332-8ee4-44ff-b5a4-5b2794512f7b",
        "Code" : "MomHardnessBc",
        "Name" : "补偿值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "89edfc2a-55e7-4225-88ae-1f016cd0eec0",
        "LabelID" : "MomHardnessTop",
        "ChildAssociations" : [ ],
        "ColumnID" : "8253ba92-974c-4d01-9a59-a902f61a0c23",
        "Code" : "MomHardnessTop",
        "Name" : "硬度值上限",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "cd51145e-3d57-42e4-bc74-01c6d24164dc",
        "LabelID" : "MomHardnessBot",
        "ChildAssociations" : [ ],
        "ColumnID" : "a7d7f3f9-c941-4951-949b-560383a11d40",
        "Code" : "MomHardnessBot",
        "Name" : "硬度值下限",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "3a9dd4f3-851e-42b4-b0f6-4afc9c678f7b",
        "LabelID" : "MomWorkshop",
        "ChildAssociations" : [ ],
        "ColumnID" : "bf941433-464a-4d9a-b90c-dbf999de5d4a",
        "Code" : "MomWorkshop",
        "Name" : "所属车间",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "1092cf0d-0bd3-41ec-bff8-0a7613a94a18",
        "Code" : "DGMOMGLSYMYDYSZMX",
        "Name" : "硬度原始值明细表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLSYMYDYSZ.DGMOMGLSYMYDYSZMX",
        "ContainElements" : [ {
          "ID" : "4e12b526-c35f-4f4d-a12e-23fb422cd88b",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "b69ec637-8056-4070-80d1-91bfe65613f1",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "f7f181f8-c65a-4d74-8af1-a0a692ba6ca1",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "6fe4dbec-4859-4b67-b461-f8bcddd8f9df",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "3dbacf5c-cde5-42f9-a187-ef519f67d5b5",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "c146ccea-4e31-460a-a3a0-f7288df2fe47",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "e24687c1-45b8-4ce2-b365-3bbddb2bdf01",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "c80ab9eb-3380-4787-add1-ff4504764321",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "98c802b8-63a3-4148-9cba-7a7ec6aaecf1",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "baa2adad-4286-4eec-8901-c2fdfb8e4493",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "8ea9b6fa-6182-42b8-9b00-944d9fe0c05c",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "69d6ed19-5ad1-43e1-b413-ed4abb352e1c",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "28fc7541-d49b-4a84-9b84-85b18a230aad",
            "Code" : "MomCreateEdit_LastChangedOn",
            "Name" : "最后修改时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          } ],
          "ColumnID" : "669128e6-0d00-4c0d-b97c-77422e2a79e9",
          "Code" : "MomCreateEdit",
          "Name" : "数据新增和更新的人和时间",
          "MDataType" : "String",
          "Length" : 36,
          "IsUdt" : true,
          "EnableRtrim" : true,
          "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
          "UdtName" : "更新信息",
          "MappingRelation" : [ {
            "c146ccea-4e31-460a-a3a0-f7288df2fe47" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "baa2adad-4286-4eec-8901-c2fdfb8e4493" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "c80ab9eb-3380-4787-add1-ff4504764321" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "69d6ed19-5ad1-43e1-b413-ed4abb352e1c" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          } ]
        }, {
          "ID" : "d473c532-c9ee-4a88-99e9-8b514aa71efc",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "76b32b7a-1303-4c35-a3df-fcaec0c8b588",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "82f0e97b-dde4-41e0-a3dc-bda7527d66b8",
          "LabelID" : "MomEquipmentName",
          "ChildAssociations" : [ ],
          "ColumnID" : "9a7c070c-5453-4cc7-b3f1-0da008890e0e",
          "Code" : "MomEquipmentName",
          "Name" : "设备名称",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "ebdc56f7-07ed-41da-8a68-3a2b15e0bbeb",
          "LabelID" : "MomOriginalValue",
          "ChildAssociations" : [ ],
          "ColumnID" : "2c57b117-581c-4b8c-afad-9ef762444537",
          "Code" : "MomOriginalValue",
          "Name" : "原始值",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "11336a00-49bd-4eef-a9aa-c96bcf9e3722",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "d473c532-c9ee-4a88-99e9-8b514aa71efc"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "4e12b526-c35f-4f4d-a12e-23fb422cd88b",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "801c90c1-0a8d-44d3-b289-359aba02cb95",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "f7f181f8-c65a-4d74-8af1-a0a692ba6ca1",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "baf89506-17a3-42d9-8ceb-0c4d43404371",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "5923f579-e811-47e1-b233-f143682e4024"
      } ],
      "RefObjectName" : "f938b23b-5edc-434e-9c35-10924033c412",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "13b2d4a6-54bf-4ae4-a249-2f4e4393a224"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "baf89506-17a3-42d9-8ceb-0c4d43404371",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "801c90c1-0a8d-44d3-b289-359aba02cb95"
    },
    "Variables" : {
      "ID" : "18f32326-8f4e-4417-98fa-5f8305f409f6",
      "Code" : "DGMOMGLSYMYDYSZVariable",
      "Name" : "硬度原始值变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYCZGL/bo-dgmomglhqyczgl-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}