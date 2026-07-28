{
  "Header" : {
    "Code" : "DGMOMGLLJPDSYMMX",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Back",
    "CertId" : null,
    "Name" : "零件盘点明细",
    "FileName" : "DGMOMGLLJPDSYMMX.be",
    "BizobjectID" : "b60fb81d-a965-fc50-be94-0abf1fd7af4f",
    "Language" : null,
    "Extendable" : false,
    "ID" : "3591f67a-ac47-4502-9ddb-62c3da529720",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "e2c87bb3-4f92-4004-89e6-0b2a779d86aa",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMJCSJLJQD.DGMOMGLFGMJCSJLJQD.Back",
      "Code" : "DgFgmComponent",
      "Name" : "零件清单实体",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "23fb43dc-1875-564b-8bd8-75bee257e0c4"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.Gsp.Sys.User",
      "Code" : "GspUser",
      "Name" : "用户",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "User"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "7f251ff8-84a7-406c-ac43-7276aad701ae",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Back",
      "Code" : "DGMOMGLSYMLJCRKBB",
      "Name" : "零件出入库报表",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "056f8714-5434-4375-8f23-33801cc31545",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Back",
      "Code" : "DGMOMGLLJPDSYMMX.be",
      "Name" : "DGMOMGLLJPDSYMMX.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b60fb81d-a965-fc50-be94-0abf1fd7af4f"
    }
  } ],
  "Content" : {
    "ID" : "3591f67a-ac47-4502-9ddb-62c3da529720",
    "Code" : "DGMOMGLLJPDSYMMX",
    "Name" : "零件盘点明细",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Back",
    "IsUseNamespaceConfig" : true,
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "6ddd8ca3-2935-4dd6-9249-35d3f8a97352",
      "Code" : "DGMOMGLLJPDSYMMX",
      "Name" : "零件盘点明细",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Back.DGMOMGLLJPDSYMMX.DGMOMGLLJPDSYMMX",
      "ContainElements" : [ {
        "ID" : "6f2b29a4-1e8b-4bc2-b55e-ddec2fd5945e",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "4f3ee69d-ea68-4cbc-95aa-3aebbb61e5af",
        "Code" : "ID",
        "Name" : "ID",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "64f7a8e9-dcc0-4c82-8a0f-05b7db158998",
        "LabelID" : "ParentID",
        "ChildAssociations" : [ ],
        "ColumnID" : "86297e12-9931-45cf-9377-cada42874d82",
        "Code" : "ParentID",
        "Name" : "上级对象主键",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "08a5ee5f-746a-4905-9857-d4bd38053e13",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "ba679024-24e6-4f06-a183-8448fb9022df",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "String",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "8a612c47-e5c9-4ec9-8a92-4543bfb1474e",
        "LabelID" : "MomCreateEdit_CreatedBy",
        "ChildAssociations" : [ ],
        "ColumnID" : "d6d288eb-691c-4b49-a951-26f85bf39615",
        "Code" : "MomCreateEdit_CreatedBy",
        "Name" : "创建人",
        "MDataType" : "String",
        "Length" : 256,
        "EnableRtrim" : true
      }, {
        "ID" : "61b1c0a3-6044-4161-97fa-500b630b7990",
        "LabelID" : "MomCreateEdit_CreatedOn",
        "ChildAssociations" : [ ],
        "ColumnID" : "315c4d9a-eb61-4dbf-b15e-6df93d34d221",
        "Code" : "MomCreateEdit_CreatedOn",
        "Name" : "创建时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "68c5b840-fb12-46c3-bee7-e8a636fb6f39",
        "LabelID" : "MomCreateEdit_LastChangedBy",
        "ChildAssociations" : [ ],
        "ColumnID" : "4d09ca5d-0cb4-42cb-bb30-660f7d6732d0",
        "Code" : "MomCreateEdit_LastChangedBy",
        "Name" : "最后修改人",
        "MDataType" : "String",
        "Length" : 256,
        "EnableRtrim" : true
      }, {
        "ID" : "d4d36f82-e4c0-4424-921e-d661b60d1e7d",
        "LabelID" : "MomCreateEdit_LastChangedOn",
        "ChildAssociations" : [ ],
        "ColumnID" : "ffbc9f69-b4f7-4298-a14b-59feb74b6e77",
        "Code" : "MomCreateEdit_LastChangedOn",
        "Name" : "最后修改时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "4468a3dc-51ab-4cc1-a72d-a5140b5fa5d9",
        "LabelID" : "MomPartId",
        "ChildAssociations" : [ {
          "ID" : "04ff3df0-50e3-4371-8d90-d456c03127f2",
          "RefElementCollection" : [ {
            "ID" : "95c56196-4369-4a65-854f-540a1f0266e9",
            "LabelID" : "MomPartId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "8b32a083-2ab3-4dfb-94d2-9841b42a8855",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "9a130930-4c6b-4f4f-82c9-9b2f7b8db403",
            "EnableRtrim" : true
          }, {
            "ID" : "43c9a258-c2b8-4e5a-babd-070433575b72",
            "LabelID" : "MomPartId_Drawing",
            "ChildAssociations" : [ ],
            "ColumnID" : "3440a1e5-17ed-40ea-8313-2f363debcbfc",
            "Code" : "Drawing",
            "Name" : "图号(零件图)",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "58231d51-eea6-49c1-848d-1badfdfcfeff",
            "EnableRtrim" : true
          }, {
            "ID" : "67abfb96-2bfa-4a3f-adee-927c90bae10e",
            "LabelID" : "MomPartId_CompCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "0c589b86-7e10-49ff-841b-eb05cb18ee38",
            "Code" : "CompCode",
            "Name" : "零件编码",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "46a9b5ac-37f1-43d4-bf88-704ea1c02904",
            "EnableRtrim" : true
          }, {
            "ID" : "5b17b7be-d2cf-4cb4-a2cf-de9d7d3c8216",
            "LabelID" : "MomPartId_CompName",
            "ChildAssociations" : [ ],
            "ColumnID" : "953bf124-f8d1-4f79-83aa-c392bfa0a328",
            "Code" : "CompName",
            "Name" : "零件名称",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "819ea6c2-a82c-4c45-94a6-9f0c354e15fa",
            "EnableRtrim" : true
          }, {
            "ID" : "af9dea4d-168d-450c-bcea-997b10515bed",
            "LabelID" : "MomPartId_Qty",
            "ChildAssociations" : [ ],
            "ColumnID" : "466fdf66-b692-4bb9-9cf2-64b3f0d37b03",
            "Code" : "Qty",
            "Name" : "数量",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "f4668274-1f1a-4b20-8234-4b2a984f627a",
            "EnableRtrim" : true
          }, {
            "ID" : "0b79e289-7456-4fed-931d-2c14dc00844c",
            "LabelID" : "MomPartId_PlmName",
            "ChildAssociations" : [ ],
            "ColumnID" : "88f0567e-ae9e-4a61-9e52-002de62e11d8",
            "Code" : "PlmName",
            "Name" : "PLM名称(零件类别)",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "11734f33-8fe5-436c-86ce-344c07cf4118",
            "EnableRtrim" : true
          }, {
            "ID" : "50f1e2cb-7b28-4254-81a7-a7513d08d523",
            "LabelID" : "MomPartId_Mrl",
            "ChildAssociations" : [ ],
            "ColumnID" : "6433fdb3-df12-483e-9b95-0ab2d07d5866",
            "Code" : "Mrl",
            "Name" : "材料",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "7649c56f-b716-427e-a324-97c773f388fc",
            "EnableRtrim" : true
          }, {
            "ID" : "69841b28-07c0-4288-ab6d-27c5bc9369bb",
            "LabelID" : "MomPartId_SingleWeight",
            "ChildAssociations" : [ ],
            "ColumnID" : "b2adb0e0-76f5-4710-a154-445fee0912ef",
            "Code" : "SingleWeight",
            "Name" : "单重",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "1d63462c-8165-46bc-a82e-9d05acc9bf01",
            "EnableRtrim" : true
          }, {
            "ID" : "5b64572d-44b6-4e79-bf54-b1359ed8b78b",
            "LabelID" : "MomPartId_RouteLine",
            "ChildAssociations" : [ ],
            "ColumnID" : "4c12ea76-649b-40de-8bf4-6a9d70ba0d35",
            "Code" : "RouteLine",
            "Name" : "工艺路线",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "6b715cae-5804-437a-9220-2c68382719bd",
            "EnableRtrim" : true
          }, {
            "ID" : "891417ce-440a-4e0f-b5b0-993cef350e07",
            "LabelID" : "MomPartId_SsbjGuid",
            "ChildAssociations" : [ ],
            "ColumnID" : "b83733ca-407d-474e-ae15-88281638d70f",
            "Code" : "SsbjGuid",
            "Name" : "所属部件GUID",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "da6a8bb3-e7be-46f2-b2d7-612524a47007",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "e2c87bb3-4f92-4004-89e6-0b2a779d86aa",
          "RefModelName" : "零件清单实体",
          "RefModelCode" : "DgFgmComponent",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMJCSJLJQD.DGMOMGLFGMJCSJLJQD.Back",
          "RefObjectID" : "3e382f86-b86f-4a97-a91e-3576e06a4f2a",
          "RefObjectCode" : "DgFgmComponent",
          "RefObjectName" : "零件清单实体",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "9a130930-4c6b-4f4f-82c9-9b2f7b8db403",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "4468a3dc-51ab-4cc1-a72d-a5140b5fa5d9",
            "TargetElementDisplay" : "零件ID"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DgFgmComponent",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMJCSJLJQD.DGMOMGLFGMJCSJLJQD.Back.DgFgmComponent"
          }
        } ],
        "ColumnID" : "ff44e684-19c1-43aa-8de1-e49378d0ac5c",
        "Code" : "MomPartId",
        "Name" : "零件ID",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b721ecbf-719d-43c6-a998-142c449bfd07",
        "LabelID" : "MomNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "8d42a0a1-5f86-4371-811e-0db3c5884fa4",
        "Code" : "MomNumber",
        "Name" : "盘点数量",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "3c7822aa-35bd-4c58-a13f-31eda6f7a04f",
        "LabelID" : "MomYKNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "82236ec3-6ae5-43ed-9f11-e8446ce30ac7",
        "Code" : "MomYKNumber",
        "Name" : "盈亏数",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "c719bf71-1d57-471a-8d1d-049277dc6924",
        "LabelID" : "MomEmployee",
        "ChildAssociations" : [ {
          "ID" : "3883377b-8c64-4595-8887-21b0dd738c0c",
          "RefElementCollection" : [ {
            "ID" : "1eb0f251-d8c7-4d36-89d9-725a77260a09",
            "LabelID" : "MomEmployee_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "634b6100-feab-41e0-be8f-6f30987ac7fd",
            "Code" : "ID",
            "Name" : "ID",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "EnableRtrim" : true
          }, {
            "ID" : "117a6cb4-46fc-4b73-b306-8c3bfd21069d",
            "LabelID" : "MomEmployee_Code",
            "ChildAssociations" : [ ],
            "ColumnID" : "3c737876-3ae5-4018-960e-b9337a0afb94",
            "Code" : "Code",
            "Name" : "编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "9d25e0d7-0fb7-435f-a2de-438d371b97e4",
            "EnableRtrim" : true
          }, {
            "ID" : "48fc1a69-148f-4bf5-9b63-6f520d1fe05f",
            "LabelID" : "MomEmployee_Name",
            "ChildAssociations" : [ ],
            "ColumnID" : "55569631-de1d-46a5-bf27-2d9663989d58",
            "Code" : "Name",
            "Name" : "名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "94fd1572-613c-4973-bf79-12e33c16a9ec",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
          "RefModelName" : "用户",
          "RefModelCode" : "GspUser",
          "RefModelPkgName" : "Inspur.GS.Gsp.Sys.User",
          "RefObjectID" : "c8b9b61f-fc8b-4d5f-921b-4f56a3b00a08",
          "RefObjectCode" : "GspUser",
          "RefObjectName" : "用户",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "SourceElementDisplay" : "ID",
            "TargetElement" : "c719bf71-1d57-471a-8d1d-049277dc6924",
            "TargetElementDisplay" : "操作人"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "90550db2-9718-4575-b91e-186d59cf4a3c",
        "Code" : "MomEmployee",
        "Name" : "操作人",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "59a4bf36-6bcb-47c0-a0ba-6c4ff35c2391",
        "LabelID" : "MomBBId",
        "ChildAssociations" : [ {
          "ID" : "a33451a6-056f-424a-89cb-321166f2049c",
          "RefElementCollection" : [ {
            "ID" : "a8c84fc0-a4b2-4c71-9de0-4731631ca398",
            "LabelID" : "MomBBId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "9c3f6dd4-0569-441d-953d-d33debc61104",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "ad0e04e5-ca7f-47a1-a8c2-03d5f15ada66",
            "EnableRtrim" : true
          }, {
            "ID" : "398b82d0-ad8d-4077-8b2c-ac42b8597e4c",
            "LabelID" : "MomBBId_MomWarehouseId",
            "ChildAssociations" : [ ],
            "ColumnID" : "f2b24f2a-74dc-44ea-b397-29060a4fc3cb",
            "Code" : "MomWarehouseId",
            "Name" : "仓库id",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "d25c4052-437c-4703-9eea-b4e1e514dbb8",
            "EnableRtrim" : true
          }, {
            "ID" : "3168024a-daf3-441b-85cc-2ab031e07ed1",
            "LabelID" : "MomBBId_MomReservoirArea",
            "ChildAssociations" : [ ],
            "ColumnID" : "1f1bdaf3-3ce8-4092-9295-16eea4758db9",
            "Code" : "MomReservoirArea",
            "Name" : "库区id",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "a6c4990e-613c-4821-a8fb-04e7347c612f",
            "EnableRtrim" : true
          }, {
            "ID" : "236970a2-6709-4c99-a1e6-a562e1a3b475",
            "LabelID" : "MomBBId_MomGoodsAllocation",
            "ChildAssociations" : [ ],
            "ColumnID" : "3b53c0a6-a75c-4d39-a9b6-25fed0b45747",
            "Code" : "MomGoodsAllocation",
            "Name" : "入库货位",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "02caac19-6f4c-4c5b-9eac-b4b0b4bc4fb1",
            "EnableRtrim" : true
          }, {
            "ID" : "ef6ccafe-e8f6-4336-8ef1-8d74be1f403f",
            "LabelID" : "MomBBId_MomProductionPlan",
            "ChildAssociations" : [ ],
            "ColumnID" : "f5e0efa0-5552-480d-91e9-be4632279095",
            "Code" : "MomProductionPlan",
            "Name" : "生产计划id",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "e13e8386-b3af-47e3-ba54-265d669d20c7",
            "EnableRtrim" : true
          }, {
            "ID" : "e43665b3-4dd0-4705-a531-ab958cf9ee24",
            "LabelID" : "MomBBId_MomBoxNo",
            "ChildAssociations" : [ ],
            "ColumnID" : "5a467c63-bbb2-4f72-a938-885faa6c7955",
            "Code" : "MomBoxNo",
            "Name" : "箱号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "f14b5822-5734-4811-aeab-646141117255",
            "EnableRtrim" : true
          }, {
            "ID" : "0f0a2057-e1a7-4ddb-9eb9-73d093b811fd",
            "LabelID" : "MomBBId_CurrentInventory",
            "ChildAssociations" : [ ],
            "ColumnID" : "f3981160-5c35-4630-8ce8-49bfe8165fb3",
            "Code" : "CurrentInventory",
            "Name" : "当前·库存",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "14b62df4-b60f-4b41-97a6-a1dc937e3bd2",
            "EnableRtrim" : true
          }, {
            "ID" : "d9dc8150-54e0-4852-9a1c-7e7a8749e437",
            "LabelID" : "MomBBId_MomJobNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "4ab7d02a-a74f-4268-a799-b25fdb913572",
            "Code" : "MomJobNumber",
            "Name" : "工号",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "04280ce5-643d-4fdc-a019-2512c6cc2b23",
            "EnableRtrim" : true
          }, {
            "ID" : "48d7e086-5bc4-4dbe-a4c0-6b4ccd509c8e",
            "LabelID" : "MomBBId_MomPartDrawingNo",
            "ChildAssociations" : [ ],
            "ColumnID" : "0c514ecd-0b55-45fa-8497-ac499b5c92ef",
            "Code" : "MomPartDrawingNo",
            "Name" : "部件图号",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "357a5ccd-852b-485c-9e57-615b5904a207",
            "EnableRtrim" : true
          }, {
            "ID" : "f9bb5312-2fbd-4c0c-9c5c-5b089d80c699",
            "LabelID" : "MomBBId_MomBJGUID",
            "ChildAssociations" : [ ],
            "ColumnID" : "176d8d24-7ae0-4733-987b-049cb6f08cba",
            "Code" : "MomBJGUID",
            "Name" : "部件guid",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "14779250-7fc3-4b1f-a465-46b89df7a6d5",
            "EnableRtrim" : true
          }, {
            "ID" : "e9dfade3-67b7-4d4a-8568-61b6cb2b483d",
            "LabelID" : "MomBBId_MomMaterialId",
            "ChildAssociations" : [ ],
            "ColumnID" : "4ea4739b-979d-497e-8516-448f914fd89f",
            "Code" : "MomMaterialId",
            "Name" : "物料ID",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "563e6414-a126-41ed-9ccd-75056ab6af60",
            "EnableRtrim" : true
          }, {
            "ID" : "74077edc-7f51-4a4e-b658-3f8c3ff736f0",
            "LabelID" : "MomBBId_MomMaterialCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "b31a10f8-60d7-4945-bc3e-003099da1c3c",
            "Code" : "MomMaterialCode",
            "Name" : "物料编码",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "b01e13a9-df4d-4070-8d36-1f190022f8cb",
            "EnableRtrim" : true
          }, {
            "ID" : "1b215451-68cd-4899-aec6-fd4f16c96060",
            "LabelID" : "MomBBId_MomWarehouseId_MomWarehouseName",
            "ChildAssociations" : [ ],
            "ColumnID" : "ac703446-d974-43fa-8454-bc7885631938",
            "Code" : "MomWarehouseName(MomWarehouseId)",
            "Name" : "仓库名称",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "e1136405-9f43-4c52-a856-877f4f6e4e6c",
            "EnableRtrim" : true
          }, {
            "ID" : "cfffbbf3-fd53-4051-a0e3-9d0dfb483792",
            "LabelID" : "MomBBId_MomReservoirArea_MomReservoirAreaName",
            "ChildAssociations" : [ ],
            "ColumnID" : "24b130c2-70a8-42d9-9edb-59c3af8dbf7d",
            "Code" : "MomReservoirAreaName(MomReservoirArea)",
            "Name" : "库区名称",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "921f277b-3cb3-427e-b7be-7c29007a4291",
            "EnableRtrim" : true
          }, {
            "ID" : "bc2ee10a-25bc-48ef-aeba-f84b150a3cc1",
            "LabelID" : "MomBBId_MomGoodsAllocation_MomGoodsAllocation",
            "ChildAssociations" : [ ],
            "ColumnID" : "9a8a3cef-86a4-4781-bdd1-4d1e7549fd2f",
            "Code" : "MomGoodsAllocation(MomGoodsAllocation)",
            "Name" : "货位",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "df821f4b-8684-4371-8fa6-f377dba3402d",
            "EnableRtrim" : true
          }, {
            "ID" : "b3b05a10-f273-4e1c-957f-7a1efa4dc591",
            "LabelID" : "MomBBId_MomPartList",
            "ChildAssociations" : [ ],
            "ColumnID" : "77cdd50e-956f-486b-993b-6c1ef49a8df0",
            "Code" : "MomPartList",
            "Name" : "零件清单id",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "6bda13d6-da8c-4e76-8815-49b1937fe889",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "7f251ff8-84a7-406c-ac43-7276aad701ae",
          "RefModelName" : "零件出入库报表",
          "RefModelCode" : "DGMOMGLSYMLJCRKBB",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Back",
          "RefObjectID" : "64ef13c4-f637-4324-b935-b5658478ee83",
          "RefObjectCode" : "DGMOMGLSYMLJCRKBB",
          "RefObjectName" : "零件出入库报表",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "ad0e04e5-ca7f-47a1-a8c2-03d5f15ada66",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "59a4bf36-6bcb-47c0-a0ba-6c4ff35c2391",
            "TargetElementDisplay" : "报表ID"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLSYMLJCRKBB",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Back.DGMOMGLSYMLJCRKBB"
          }
        } ],
        "ColumnID" : "78ab4b97-7235-4703-94f1-7d3a5af892d9",
        "Code" : "MomBBId",
        "Name" : "报表ID",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "5da3c141-dcb4-4fa9-995d-31552526dafe",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "6f2b29a4-1e8b-4bc2-b55e-ddec2fd5945e",
        "GenerateType" : ""
      },
      "BelongModelID" : "3591f67a-ac47-4502-9ddb-62c3da529720"
    },
    "Variables" : {
      "ID" : "0732696a-25bc-44ff-a5fc-3152dafd0cf9",
      "Code" : "DGMOMGLLJPDSYMMXVariable",
      "Name" : "零件盘点明细变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLLJPDSYM/bo-dgmomglljpdsym-back/metadata/be",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}