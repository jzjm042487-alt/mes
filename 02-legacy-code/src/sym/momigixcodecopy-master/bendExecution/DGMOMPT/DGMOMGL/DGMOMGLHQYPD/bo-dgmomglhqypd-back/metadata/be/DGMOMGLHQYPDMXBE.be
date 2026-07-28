{
  "Header" : {
    "Code" : "DGMOMGLHQYPDMXBE",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back",
    "CertId" : null,
    "Name" : "盘点明细",
    "FileName" : "DGMOMGLHQYPDMXBE.be",
    "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c",
    "Language" : null,
    "Extendable" : false,
    "ID" : "c471c476-85bd-4af1-bf7a-374036e5e707",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "90cd86d6-dcc5-4907-b058-4cd940443de7",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
      "Code" : "DGMOMGLLJJCKGLKCMX",
      "Name" : "库存明细",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "2ff5ae52-f3cb-20da-81eb-5f98aa9232b1"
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
      "ID" : "222026c6-1e9a-4018-abd1-2653fdd82ae0",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back",
      "Code" : "DGMOMGLHQYPDMXBE.be",
      "Name" : "DGMOMGLHQYPDMXBE.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c"
    }
  } ],
  "Content" : {
    "ID" : "c471c476-85bd-4af1-bf7a-374036e5e707",
    "Code" : "DGMOMGLHQYPDMXBE",
    "Name" : "盘点明细",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back",
    "IsUseNamespaceConfig" : true,
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "77b7cedb-9541-410a-beec-a0aeca6b794b",
      "Code" : "DGMOMGLHQYPDMXBE",
      "Name" : "盘点明细",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLHQYPDMXBE.DGMOMGLHQYPDMXBE",
      "ContainElements" : [ {
        "ID" : "90cf570e-8f3b-4946-ab3d-f277f1c64ec9",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "21f3b362-9662-4c21-82a1-6e0a11866c5c",
        "Code" : "ID",
        "Name" : "ID",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "03ff3e9b-fd6e-49a7-b8fb-82cc10297991",
        "LabelID" : "ParentID",
        "ChildAssociations" : [ ],
        "ColumnID" : "a2a82e44-d426-43ee-ae3d-a6e84531c62a",
        "Code" : "ParentID",
        "Name" : "上级对象主键",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "2d2d4148-f155-48e3-bef6-0e1d5d9886d8",
        "LabelID" : "MomInventoryDetailsId",
        "ChildAssociations" : [ {
          "ID" : "8d080cd9-b290-429c-88d9-48061ea59ab8",
          "RefElementCollection" : [ {
            "ID" : "1940f597-01cb-428f-a7bc-1b2a485f5500",
            "LabelID" : "MomInventoryDetailsId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "4fee5bc4-dccc-4e43-a59b-a08f848dab37",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "3b3626ba-2bb4-4f5a-b8bf-5589001e6f89",
            "EnableRtrim" : true
          }, {
            "ID" : "bd5c4aff-39d6-4f48-bf2e-ced49969b395",
            "LabelID" : "MomInventoryDetailsId_MomAvailableStock",
            "ChildAssociations" : [ ],
            "ColumnID" : "c0198a24-6e29-459c-badd-bf87b6002a88",
            "Code" : "MomAvailableStock",
            "Name" : "可用库存",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "27df12a5-7fc4-4c02-bfe3-4f8fa4762423",
            "EnableRtrim" : true
          }, {
            "ID" : "3c632afd-4042-4b90-90b5-4615df068fc2",
            "LabelID" : "MomInventoryDetailsId_MomOutBoundQuantity",
            "ChildAssociations" : [ ],
            "ColumnID" : "00e7acd1-77f2-47c5-a45d-efa653d961d7",
            "Code" : "MomOutBoundQuantity",
            "Name" : "待出库数量",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "7d0ada71-f6ec-4359-b78a-45b84f853186",
            "EnableRtrim" : true
          }, {
            "ID" : "d8aed406-32d3-421b-b574-a5cdb57bf847",
            "LabelID" : "MomInventoryDetailsId_MomPhysicallnventory",
            "ChildAssociations" : [ ],
            "ColumnID" : "3d80b337-e89d-49c3-9a51-4eba6ed8bca0",
            "Code" : "MomPhysicallnventory",
            "Name" : "实物库存",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "7dcef479-e2d5-4a48-b72f-a3f96a061b13",
            "EnableRtrim" : true
          }, {
            "ID" : "3566534a-3b31-450c-9e7b-bbe69c81b989",
            "LabelID" : "MomInventoryDetailsId_MomCollectibleQuantity",
            "ChildAssociations" : [ ],
            "ColumnID" : "f2260e60-ed84-4ac8-b8b3-55d83d4798fa",
            "Code" : "MomCollectibleQuantity",
            "Name" : "可领用库存",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "3b261775-bcc4-4be5-9e7e-0cf46548818b",
            "EnableRtrim" : true
          }, {
            "ID" : "c2416a9e-3a88-4c48-8349-0b1e8fa5ea8e",
            "LabelID" : "MomInventoryDetailsId_MomInspectionCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "24cf3a3c-0544-4830-a15e-a4aa83b0f9a5",
            "Code" : "MomInspectionCode",
            "Name" : "检验编码",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "60647709-70b0-470b-97ab-5b059ce03885",
            "EnableRtrim" : true
          }, {
            "ID" : "6e8c2724-f04d-47ef-8d01-872303cb59bb",
            "LabelID" : "MomInventoryDetailsId_MomPeriodValidity",
            "ChildAssociations" : [ ],
            "ColumnID" : "cecf3127-c240-4b8b-93b0-0ca19e1c6b2e",
            "Code" : "MomPeriodValidity",
            "Name" : "有效期",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "dc288be3-1c52-48a2-bca9-0e3b535fbb0c",
            "EnableRtrim" : true
          }, {
            "ID" : "3b580bbe-2c2f-4a83-b629-5a0084f47ae9",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "b45e2ddf-ce46-4735-8f4e-ad68aaeca24e",
            "Code" : "MomMaterialCode(MomMaterialId)",
            "Name" : "物料编码",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "60f610eb-b0fa-47ca-a272-ffb59ad9aec4",
            "EnableRtrim" : true
          }, {
            "ID" : "94c24d81-e610-4eb3-b5da-b1953e2818d3",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomMaterialName",
            "ChildAssociations" : [ ],
            "ColumnID" : "07205bd0-f991-4f6c-a8a8-f9150a7851c7",
            "Code" : "MomMaterialName(MomMaterialId)",
            "Name" : "物料名称",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "817843b3-c8db-4bed-aebc-7185a2aab1d7",
            "EnableRtrim" : true
          }, {
            "ID" : "9f224382-2c06-4a47-b972-83d7a31148b3",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomSpecifications",
            "ChildAssociations" : [ ],
            "ColumnID" : "322ee288-5858-4f66-8f35-d2228552c438",
            "Code" : "MomSpecifications(MomMaterialId)",
            "Name" : "规格",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "3f105a63-7f78-4e77-ad45-9d93f01fc360",
            "EnableRtrim" : true
          }, {
            "ID" : "d007bb89-07d8-490d-9e14-2e1131bc5c2a",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomMark",
            "ChildAssociations" : [ ],
            "ColumnID" : "99b24b3c-59bb-4eb7-9768-8cf1c0af2e48",
            "Code" : "MomMark(MomMaterialId)",
            "Name" : "牌号",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "30d5455e-a15a-4049-9c01-23c63107ba3a",
            "EnableRtrim" : true
          }, {
            "ID" : "a30b2b4b-22e5-4924-8b44-0f803d3747f7",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
            "ChildAssociations" : [ ],
            "ColumnID" : "362e593f-5efa-4106-b0b8-2510e9b24121",
            "Code" : "MomPeriodValidity(MomMaterialId)",
            "Name" : "有效期",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "a534a53e-4628-408c-8a6a-0beb47e5f8f4",
            "EnableRtrim" : true
          }, {
            "ID" : "5a5e7179-7751-4cec-94f7-db0cf92a682f",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "2dd4f5fa-011e-46bd-8d68-751d37430e86",
            "Code" : "MomInspectionCode(MomMaterialId)",
            "Name" : "检验编码",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "f2c20828-271d-457e-91ed-877658a45973",
            "EnableRtrim" : true
          }, {
            "ID" : "3a04404e-ae4c-4076-a5d0-7aa01b4cb5b2",
            "LabelID" : "MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
            "ChildAssociations" : [ ],
            "ColumnID" : "9a8a3cef-86a4-4781-bdd1-4d1e7549fd2f",
            "Code" : "MomGoodsAllocation(MomGoodsAllocationId)",
            "Name" : "货位",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "3618fd87-2f9d-432e-baf7-41e836cf5b8d",
            "EnableRtrim" : true
          }, {
            "ID" : "1b8c3cc8-e539-40a4-9dbe-2b6a18dd8a6a",
            "LabelID" : "MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
            "ChildAssociations" : [ ],
            "ColumnID" : "24b130c2-70a8-42d9-9edb-59c3af8dbf7d",
            "Code" : "MomReservoirAreaName(MomReservoirAreaId)",
            "Name" : "库区名称",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "aa2197c8-2365-4789-8eed-7b258822374a",
            "EnableRtrim" : true
          }, {
            "ID" : "aa6ea126-a5c5-4440-9e00-ffa2331c7523",
            "LabelID" : "MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType",
            "ChildAssociations" : [ ],
            "ColumnID" : "f1d765a8-2971-49c8-be7c-5a85ec5b26a7",
            "Code" : "MomReservoirAreaType(MomReservoirAreaId)",
            "Name" : "库区类型",
            "ObjectType" : "Enum",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "c5d9ec56-404b-4c63-8c84-a86347d97dbe",
            "EnableRtrim" : true,
            "EnumIndexType" : 1,
            "ContainEnumValues" : [ {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLHQYPDMXBE.DGMOMGLHQYPDMXBE.MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType.0",
              "Index" : 0,
              "IsDefaultEnum" : true,
              "StringIndex" : "0",
              "Value" : "0",
              "Name" : "普通存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLHQYPDMXBE.DGMOMGLHQYPDMXBE.MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType.1",
              "Index" : 1,
              "IsDefaultEnum" : false,
              "StringIndex" : "1",
              "Value" : "1",
              "Name" : "烘焙存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLHQYPDMXBE.DGMOMGLHQYPDMXBE.MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType.2",
              "Index" : 2,
              "IsDefaultEnum" : false,
              "StringIndex" : "2",
              "Value" : "2",
              "Name" : "在制品存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLHQYPDMXBE.DGMOMGLHQYPDMXBE.MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType.3",
              "Index" : 3,
              "IsDefaultEnum" : false,
              "StringIndex" : "3",
              "Value" : "3",
              "Name" : "超期检修存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLHQYPDMXBE.DGMOMGLHQYPDMXBE.MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType.4",
              "Index" : 4,
              "IsDefaultEnum" : false,
              "StringIndex" : "4",
              "Value" : "4",
              "Name" : "报废存储"
            } ]
          }, {
            "ID" : "6593dd9d-f212-492d-a135-662c45e1fa85",
            "LabelID" : "MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "17a7abf3-027d-4419-83d3-7bdcfced202c",
            "Code" : "MomReservoirAreaCode(MomReservoirAreaId)",
            "Name" : "库区编码",
            "MDataType" : "String",
            "Length" : 30,
            "IsRefElement" : true,
            "RefElementID" : "127c4e51-920a-4148-b2dc-e5311b51bc8f",
            "EnableRtrim" : true,
            "BillCodeConfig" : {
              "CanBillCode" : true,
              "CodeGenerateOccasion" : "SavingTime",
              "BillCodeName" : "库区编码",
              "BillCodeID" : "b8e1ba35-4447-44b6-90d7-0d78da17e0ba"
            }
          } ],
          "RefModelID" : "90cd86d6-dcc5-4907-b058-4cd940443de7",
          "RefModelName" : "库存明细",
          "RefModelCode" : "DGMOMGLLJJCKGLKCMX",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
          "RefObjectID" : "2266a31d-67de-40d9-b9b2-8447243c04fb",
          "RefObjectCode" : "DGMOMGLLJJCKGLKCMX",
          "RefObjectName" : "库存明细",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "3b3626ba-2bb4-4f5a-b8bf-5589001e6f89",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "2d2d4148-f155-48e3-bef6-0e1d5d9886d8",
            "TargetElementDisplay" : "库存明细id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLKCMX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back.DGMOMGLLJJCKGLKCMX"
          }
        } ],
        "ColumnID" : "69692ef7-984d-47eb-8657-71b88934e931",
        "Code" : "MomInventoryDetailsId",
        "Name" : "库存明细id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3d75eed5-010e-43e2-86b3-65103d8b315f",
        "LabelID" : "MomEmployeeId",
        "ChildAssociations" : [ {
          "ID" : "439ed1fa-d3bb-4105-a841-0094f3704a99",
          "RefElementCollection" : [ {
            "ID" : "02bd64ea-be5b-44eb-b67e-d8cfcd814a26",
            "LabelID" : "MomEmployeeId_ID",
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
            "ID" : "4dbb4f23-829c-4f2b-baec-c37e3c214065",
            "LabelID" : "MomEmployeeId_Code",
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
            "ID" : "91d27681-0966-4e22-b4ea-4a6cfcc37713",
            "LabelID" : "MomEmployeeId_Name",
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
            "TargetElement" : "3d75eed5-010e-43e2-86b3-65103d8b315f",
            "TargetElementDisplay" : "操作人员"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "32466699-74cc-4677-aeb0-402c17cb2e57",
        "Code" : "MomEmployeeId",
        "Name" : "操作人员",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "DefaultValue" : "{\"expr\":\"DefaultFunction.GetSessionValue(\\\"UserId\\\")\",\"sexpr\":\"\"}",
        "DefaultValueType" : 1,
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "722f9aed-e39e-4b58-b58d-a9abd3e7555d",
        "LabelID" : "MomInventoryTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "d225f125-b39c-430b-b9f1-35eb57be7a67",
        "Code" : "MomInventoryTime",
        "Name" : "盘点时间",
        "MDataType" : "DateTime",
        "DefaultValue" : "{\"expr\":\"DefaultFunction.GetSessionValue(\\\"CurrentDateTime\\\")\",\"sexpr\":\"\"}",
        "DefaultValueType" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "58bfbbb7-acf7-4c5f-8ca3-83091e57ef61",
        "LabelID" : "MomCreateEdit_CreatedBy",
        "ChildAssociations" : [ ],
        "ColumnID" : "b0a7a7b7-8347-43f0-89a2-da47878bb6ce",
        "Code" : "MomCreateEdit_CreatedBy",
        "Name" : "创建人",
        "MDataType" : "String",
        "Length" : 256,
        "EnableRtrim" : true
      }, {
        "ID" : "ca863fce-3a7c-43e8-adbf-226198693227",
        "LabelID" : "MomCreateEdit_CreatedOn",
        "ChildAssociations" : [ ],
        "ColumnID" : "91ebe6bb-d7ac-49b4-864a-694d5877e110",
        "Code" : "MomCreateEdit_CreatedOn",
        "Name" : "创建时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "1f3a5db5-c9a2-4178-aa16-0b696ce4563f",
        "LabelID" : "MomCreateEdit_LastChangedBy",
        "ChildAssociations" : [ ],
        "ColumnID" : "f7cb911b-24a1-4ffd-b38a-8f7e91d1811b",
        "Code" : "MomCreateEdit_LastChangedBy",
        "Name" : "最后修改人",
        "MDataType" : "String",
        "Length" : 256,
        "EnableRtrim" : true
      }, {
        "ID" : "df086332-6a71-411f-a838-5220c8c38dd2",
        "LabelID" : "MomCreateEdit_LastChangedOn",
        "ChildAssociations" : [ ],
        "ColumnID" : "68691d9c-9d17-4b42-8880-9c81fe7ceba3",
        "Code" : "MomCreateEdit_LastChangedOn",
        "Name" : "最后修改时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "c890debe-400f-46a1-b7a1-9d357ca5a378",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "06b68458-f39d-41bb-88e8-51ae90c5f2ee",
        "Code" : "MomDataState",
        "Name" : "数据状态（0：有效 1：无效）",
        "MDataType" : "String",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "6b0a34c9-a3f8-46ad-bc0a-d08d5d4216c4",
        "LabelID" : "MomSLCRKXX",
        "ChildAssociations" : [ ],
        "ColumnID" : "66d6f291-f99f-40d2-88db-411fe090072c",
        "Code" : "MomSLCRKXX",
        "Name" : "申领出入库信息",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1f61d6b7-5407-4156-ba3f-11d76aee8d2e",
        "LabelID" : "MomInventoryNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "055d3462-e559-45e5-af3e-3f77552c4e76",
        "Code" : "MomInventoryNumber",
        "Name" : "盘点数量",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "5527ebe8-dc0c-4b05-950e-6b1f8b7844e6",
        "LabelID" : "ProfitLossFigures",
        "ChildAssociations" : [ ],
        "ColumnID" : "1b8b7cc5-fb9e-455d-bc2a-f67974ff95c9",
        "Code" : "ProfitLossFigures",
        "Name" : "盈亏数",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "2b889be5-3613-4283-844c-932f5587d903",
        "LabelID" : "MomPhysicalInventory",
        "ChildAssociations" : [ ],
        "ColumnID" : "5232ff70-80b4-48f5-a60a-52052272a009",
        "Code" : "MomPhysicalInventory",
        "Name" : "实物库存",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "5bc1bd6b-d47e-406d-9245-3b3dbfae5942",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "90cf570e-8f3b-4946-ab3d-f277f1c64ec9",
        "GenerateType" : ""
      },
      "BelongModelID" : "c471c476-85bd-4af1-bf7a-374036e5e707"
    },
    "Variables" : {
      "ID" : "28425a02-7630-44dc-b8b3-79736a3adb07",
      "Code" : "DGMOMGLHQYPDMXBEVariable",
      "Name" : "盘点明细变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-back/metadata/be",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}