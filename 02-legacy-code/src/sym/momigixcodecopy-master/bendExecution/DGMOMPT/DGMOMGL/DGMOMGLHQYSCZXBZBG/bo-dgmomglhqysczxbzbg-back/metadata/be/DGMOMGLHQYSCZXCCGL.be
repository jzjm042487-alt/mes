{
  "Header" : {
    "Code" : "DGMOMGLHQYSCZXCCGL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back",
    "CertId" : null,
    "Name" : "仓储管理",
    "FileName" : "DGMOMGLHQYSCZXCCGL.be",
    "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "373b2591-dba2-4af5-88ab-cd1d88a8b94f",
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
      "ID" : "b559b1cd-339f-4122-8e78-0508be426ac7",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back",
      "Code" : "DGMOMGLHQYSCZXCCGL.be",
      "Name" : "DGMOMGLHQYSCZXCCGL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82"
    }
  } ],
  "Content" : {
    "ID" : "373b2591-dba2-4af5-88ab-cd1d88a8b94f",
    "Code" : "DGMOMGLHQYSCZXCCGL",
    "Name" : "仓储管理",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "b85927b0-672f-4869-b9f4-f43abca67782"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "c1a7151a-e32f-4348-82c4-cb8f65166ede",
      "Code" : "DGMOMGLHQYSCZXCCGL",
      "Name" : "仓储管理",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXCCGL.DGMOMGLHQYSCZXCCGL",
      "ContainElements" : [ {
        "ID" : "e3dde3c5-77b0-4fff-aca6-f172dd416c8c",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "964cb539-5950-4e05-946a-e39591ced8ba",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "b85927b0-672f-4869-b9f4-f43abca67782",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "45a8bf60-feb5-443e-95a3-8b28272f9823",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "f4422d2b-459f-4884-9263-544131fbdb7c",
        "LabelID" : "OrderNoId",
        "ChildAssociations" : [ ],
        "ColumnID" : "64ccd729-cd4a-4686-b34e-d88120dc0b67",
        "Code" : "OrderNoId",
        "Name" : "出库单id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "2d3db9c5-0fbd-49e3-99ac-6536e5108d85",
        "LabelID" : "OrderNO",
        "ChildAssociations" : [ ],
        "ColumnID" : "ea36b55b-b545-4edf-96aa-12e696765e0e",
        "Code" : "OrderNO",
        "Name" : "出库单单号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "27afc2d8-69ee-41cc-ac8b-95734c5722f2",
        "LabelID" : "CustomerId",
        "ChildAssociations" : [ ],
        "ColumnID" : "fc51c958-b3a3-407f-96a6-0a38c779b40d",
        "Code" : "CustomerId",
        "Name" : "工厂id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a3f1ae90-f040-42dc-a9fe-b095273cd207",
        "LabelID" : "WareHouseID",
        "ChildAssociations" : [ ],
        "ColumnID" : "efbddce9-3440-46f4-891f-15044241544c",
        "Code" : "WareHouseID",
        "Name" : "仓库id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "005d4b24-1811-475a-87ad-ba4eea734eb0",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "027624b9-7c52-49a6-92ce-261cea7c2722",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "db04ac8b-625b-4c78-8c37-9bdd6c6b2e19",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "c1b3d797-7a76-42f0-9ff5-1f6e05f20cf4",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "74f53136-1e3e-4dec-a330-0e6415efb440",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "c3395841-2dab-4ca5-9039-c3846c5ed18d",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "c1d9017a-f369-422f-8661-c679e5908dcb",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "a2f06f95-cac3-4b86-9a20-2bdcc53f1340",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a2ef3a62-45b6-44ad-970a-0f8bd647dedd",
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
          "c1b3d797-7a76-42f0-9ff5-1f6e05f20cf4" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "a2f06f95-cac3-4b86-9a20-2bdcc53f1340" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "027624b9-7c52-49a6-92ce-261cea7c2722" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "c3395841-2dab-4ca5-9039-c3846c5ed18d" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "77449fb6-f80d-4d31-8627-25ae61e1345a",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "3d2fa8f1-810f-46d8-a11d-20941c71f367",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "dcebdcd7-3137-4042-bccb-749bfd8e2200",
        "Code" : "DGMOMGLHQYSCZXCCGLMX",
        "Name" : "仓储管理明细",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXCCGL.DGMOMGLHQYSCZXCCGLMX",
        "ContainElements" : [ {
          "ID" : "ef801d3f-cb55-4b31-ba08-1747a7cd4bf1",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "829d0858-fc37-4890-a08d-28898b8b66b5",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "c3b6681e-447a-4d6e-bd9f-fadeaa2f070c",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "0c150c46-4d7a-4d6f-bf8c-38d74353722b",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "0190e1d8-9769-4baf-9567-9e1572ee3788",
          "LabelID" : "OrderNoDetailId",
          "ChildAssociations" : [ ],
          "ColumnID" : "4e4b9abf-056b-492d-bf5b-1d1e8d012947",
          "Code" : "OrderNoDetailId",
          "Name" : "出库单明细",
          "MDataType" : "String",
          "Length" : 50,
          "EnableRtrim" : true
        }, {
          "ID" : "00ae8002-0c37-4ec6-b0f3-bc9c0aae0338",
          "LabelID" : "OrderNoId",
          "ChildAssociations" : [ ],
          "ColumnID" : "b2db2733-2f10-474d-8a41-b6b608a3311f",
          "Code" : "OrderNoId",
          "Name" : "出库单id",
          "MDataType" : "String",
          "Length" : 50,
          "EnableRtrim" : true
        }, {
          "ID" : "687b55ce-9d5b-43af-8891-507b705777de",
          "LabelID" : "OrderNo",
          "ChildAssociations" : [ ],
          "ColumnID" : "aaa4d346-a8b0-441d-9e5d-24fc8f587b7d",
          "Code" : "OrderNo",
          "Name" : "出库单号",
          "MDataType" : "String",
          "Length" : 50,
          "EnableRtrim" : true
        }, {
          "ID" : "97156cb8-d9a1-4631-91f6-179147c35543",
          "LabelID" : "OrderLineNo",
          "ChildAssociations" : [ ],
          "ColumnID" : "6c25a201-8820-4b03-a175-0fc44f9ece1e",
          "Code" : "OrderLineNo",
          "Name" : "出库单行号",
          "MDataType" : "String",
          "Length" : 50,
          "EnableRtrim" : true
        }, {
          "ID" : "f880c220-d1c9-42bf-8d11-66b292bf3f47",
          "LabelID" : "SAPOrderNo",
          "ChildAssociations" : [ ],
          "ColumnID" : "8ff49a3c-0dfd-451c-988e-8ec597274b62",
          "Code" : "SAPOrderNo",
          "Name" : "sap单号",
          "MDataType" : "String",
          "Length" : 50,
          "EnableRtrim" : true
        }, {
          "ID" : "5de3131f-b7f6-4da0-94e0-713a4daa6a01",
          "LabelID" : "SAPOrderLineNo",
          "ChildAssociations" : [ ],
          "ColumnID" : "490bf630-caeb-4700-ba3c-96fae2d65b6b",
          "Code" : "SAPOrderLineNo",
          "Name" : "sap单行号",
          "MDataType" : "String",
          "Length" : 50,
          "EnableRtrim" : true
        }, {
          "ID" : "438d860a-81b9-4ae7-8a8c-41c487a2bb7b",
          "LabelID" : "ShipTime",
          "ChildAssociations" : [ ],
          "ColumnID" : "d6300a9c-a0c0-4052-8c7f-8c8313ad1912",
          "Code" : "ShipTime",
          "Name" : "发运时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "2c7cdcc0-c93b-49e2-b39c-88186613567d",
          "LabelID" : "Lgort",
          "ChildAssociations" : [ ],
          "ColumnID" : "766ee7f0-7a15-46df-b0f7-8bab0f33bfa8",
          "Code" : "Lgort",
          "Name" : "出库库存地点",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "9e627806-aae1-497c-ab7c-225b769f7344",
          "LabelID" : "SKU",
          "ChildAssociations" : [ ],
          "ColumnID" : "d48bdf9a-61fd-4bc8-9d16-0f6a61f44656",
          "Code" : "SKU",
          "Name" : "物料编码",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "3d5818b6-f6c8-4ae5-86db-8b4fc0a23b37",
          "LabelID" : "SKUDescr",
          "ChildAssociations" : [ ],
          "ColumnID" : "39775659-5aa2-4ca6-82a2-4597fa1708db",
          "Code" : "SKUDescr",
          "Name" : "物料描述",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "106d6951-693a-4724-a70b-2bdce47aaca8",
          "LabelID" : "QCNo",
          "ChildAssociations" : [ ],
          "ColumnID" : "7d8d5aad-0d63-4690-bd13-88416e8ed3c9",
          "Code" : "QCNo",
          "Name" : "检验标号",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "4311652d-3c12-472a-8cc9-4d9e88b5db90",
          "LabelID" : "SAPBatch",
          "ChildAssociations" : [ ],
          "ColumnID" : "0ee89754-ba09-4d9c-87df-2d79e01ece36",
          "Code" : "SAPBatch",
          "Name" : "sap批次",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "1bdb5e18-55d2-4116-aca9-d9d25ec7bc83",
          "LabelID" : "BatchNo",
          "ChildAssociations" : [ ],
          "ColumnID" : "65b5a989-8aa5-47d2-8dd1-56afe0ed213d",
          "Code" : "BatchNo",
          "Name" : "炉批次号",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "1cd12fc9-16a2-4245-8da8-3695a884e98d",
          "LabelID" : "PipeNo",
          "ChildAssociations" : [ ],
          "ColumnID" : "329cb37a-8baa-4d5b-9827-d6205e8e4a64",
          "Code" : "PipeNo",
          "Name" : "管件号",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "534c02cb-0a3d-45bd-8d39-ea0fbec791bf",
          "LabelID" : "ConsumeBranch",
          "ChildAssociations" : [ ],
          "ColumnID" : "8a6512a4-f300-490d-a128-15f6a1052722",
          "Code" : "ConsumeBranch",
          "Name" : "领料单位",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "27b052da-8cb7-4e94-bdb6-546b78c3f34b",
          "LabelID" : "VehicleNo",
          "ChildAssociations" : [ ],
          "ColumnID" : "bb9f6a2e-d357-46f5-a023-36e7d262fce8",
          "Code" : "VehicleNo",
          "Name" : "运输车号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "fafd4d2f-1d38-45e5-af46-3eafa97fa894",
          "LabelID" : "BranchQty",
          "ChildAssociations" : [ ],
          "ColumnID" : "c1345dec-8fbc-441b-b8d9-102162db860a",
          "Code" : "BranchQty",
          "Name" : "支数",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "9d7211a8-c078-412a-82d3-495c152826d2",
          "LabelID" : "Length",
          "ChildAssociations" : [ ],
          "ColumnID" : "b588a426-ad04-41c7-828a-4b560de8f96f",
          "Code" : "Length",
          "Name" : "长度",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "20dc96ca-4c42-40d4-872c-242db86be3e2",
          "LabelID" : "Width",
          "ChildAssociations" : [ ],
          "ColumnID" : "e263c459-fb21-4586-984c-8880fd249f2a",
          "Code" : "Width",
          "Name" : "宽度",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "0d2033c7-ed93-46c2-93a7-6e5ff07a8b70",
          "LabelID" : "ThickNess",
          "ChildAssociations" : [ ],
          "ColumnID" : "b41c05ce-d0bb-4ad1-a773-c560e16dc00a",
          "Code" : "ThickNess",
          "Name" : "壁厚",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "c7aa0d06-cbc8-4384-90e1-bc8eb3cf52b2",
          "LabelID" : "Weight",
          "ChildAssociations" : [ ],
          "ColumnID" : "d4f51557-9c14-433d-94c5-04a31acc0143",
          "Code" : "Weight",
          "Name" : "总重",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "d03cd900-b859-425b-aa85-5b989fc44588",
          "LabelID" : "JobNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "48e46ac0-4dfb-4f81-a3ba-d6837570287a",
          "Code" : "JobNumber",
          "Name" : "工号",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "59bad423-3f57-4f63-825f-adb987cbdea0",
          "LabelID" : "FIGURENo",
          "ChildAssociations" : [ ],
          "ColumnID" : "e2bf49a6-8f0f-4349-8136-489743498b2f",
          "Code" : "FIGURENo",
          "Name" : "图号",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "2f2c103f-1835-4b5d-a1c0-f978535cf53a",
          "LabelID" : "ConsumeWho",
          "ChildAssociations" : [ ],
          "ColumnID" : "cfd2816f-3c0e-4117-ae0f-73a5e45f13c5",
          "Code" : "ConsumeWho",
          "Name" : "领料人",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "a14b0e1d-fa75-4044-b9ad-353b4b166954",
          "LabelID" : "KeepWho",
          "ChildAssociations" : [ ],
          "ColumnID" : "141d6c3e-8b0c-40ab-bee2-40777e63c262",
          "Code" : "KeepWho",
          "Name" : "保管人",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "e6d5212e-243a-48cd-8ad5-8fe4f908b64a",
          "LabelID" : "PreparerWho",
          "ChildAssociations" : [ ],
          "ColumnID" : "19f24492-943c-48c4-a538-e0d56f75224c",
          "Code" : "PreparerWho",
          "Name" : "制单人",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "bc737743-ed24-4520-9487-81d4deef1cca",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "367844fc-ea93-4aea-becc-43fc9f0908b9",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "0c0e4274-abbb-44aa-a9f8-4d33e3053f5d",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "d59ea4ed-95c2-48bb-9923-536b6484a107",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "f9808f47-04d3-40e7-b6f1-a84ada9dccc2",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "d201f6c9-f13b-46a8-8201-12fca16aed4e",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "dd83a56b-4cb2-4762-9435-4e18957495e9",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "680d11d3-2296-46b3-8927-8ef2baf81122",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "12ede4cb-7403-41d6-87cb-6380705c0a71",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "d4dd94ae-154d-4ad6-9ee9-5a3b8f1f0803",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "25742f40-ff07-4189-bffa-b2f2d5f332d4",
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
            "d201f6c9-f13b-46a8-8201-12fca16aed4e" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "680d11d3-2296-46b3-8927-8ef2baf81122" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "d59ea4ed-95c2-48bb-9923-536b6484a107" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "d4dd94ae-154d-4ad6-9ee9-5a3b8f1f0803" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          } ]
        }, {
          "ID" : "34ac7a98-d8ad-460f-8e53-6704d3771f04",
          "LabelID" : "SupplierName",
          "ChildAssociations" : [ ],
          "ColumnID" : "b1d415db-0a82-4dfa-a798-27b64349af81",
          "Code" : "SupplierName",
          "Name" : "供应商名字",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "8eaddb36-1edf-4194-ac97-36c9ac29d89f",
          "LabelID" : "PackageNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "816e5a66-329e-43f5-865e-cdff34c0cfe2",
          "Code" : "PackageNumber",
          "Name" : "包数",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "88676c29-5467-41a8-85c8-9beff9367351",
          "LabelID" : "Manufacturer",
          "ChildAssociations" : [ ],
          "ColumnID" : "6ee6e736-b925-499c-b36b-ef4bf8f94a84",
          "Code" : "Manufacturer",
          "Name" : "生产厂家",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "4f8e0b17-853c-49eb-b3af-c6c18f972866",
          "LabelID" : "WeldValidity",
          "ChildAssociations" : [ ],
          "ColumnID" : "5484b96d-795c-4130-b0ea-c4b461978328",
          "Code" : "WeldValidity",
          "Name" : "焊材有效期",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "5771d13c-148d-4910-8318-40e714fe7b18",
          "LabelID" : "MomSyncStatus",
          "ChildAssociations" : [ ],
          "ColumnID" : "c705b6e8-7c30-47ad-b85e-a3083060c8f3",
          "Code" : "MomSyncStatus",
          "Name" : "同步状态（1：是 0：否）",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXCCGL.DGMOMGLHQYSCZXCCGLMX.MomSyncStatus.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "否"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXCCGL.DGMOMGLHQYSCZXCCGLMX.MomSyncStatus.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "是"
          } ]
        }, {
          "ID" : "6b3df291-dbb2-4de8-85e0-ea9a7ea4741b",
          "LabelID" : "Dedicated",
          "ChildAssociations" : [ ],
          "ColumnID" : "a1e8f7dd-c430-4fa9-b16c-14b5eb978889",
          "Code" : "Dedicated",
          "Name" : "是否专用（N－否 Y－是）",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "5ba4a86a-017b-497f-b5bd-93c7b5d45772",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "bc737743-ed24-4520-9487-81d4deef1cca"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "ef801d3f-cb55-4b31-ba08-1747a7cd4bf1",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "373b2591-dba2-4af5-88ab-cd1d88a8b94f",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "c3b6681e-447a-4d6e-bd9f-fadeaa2f070c",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "e3dde3c5-77b0-4fff-aca6-f172dd416c8c",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "c1a7151a-e32f-4348-82c4-cb8f65166ede"
      } ],
      "RefObjectName" : "763c2769-5db8-491b-b29a-15abcfc9aa0f",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "77449fb6-f80d-4d31-8627-25ae61e1345a"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "e3dde3c5-77b0-4fff-aca6-f172dd416c8c",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "373b2591-dba2-4af5-88ab-cd1d88a8b94f"
    },
    "Variables" : {
      "ID" : "53fe78f4-3592-4c6a-8cce-c9817326d248",
      "Code" : "DGMOMGLHQYSCZXCCGLVariable",
      "Name" : "仓储管理变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}