
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件出入库报表',
    enableValidate: false
})

@Injectable()
export class Externalcontainer6689inventoryinquiryDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        name: "{{externalcontainer_6689_inventoryinquiry_momWarehouseId_MomWarehouseId_MomWarehouseName_c033c5c7_n74c}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{externalcontainer_6689_inventoryinquiry_momReservoirArea_MomReservoirArea_MomReservoirAreaName_f0e58da9_ekt2}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{externalcontainer_6689_inventoryinquiry_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a853a6da_2tnt}}",
        binding: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Farm',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_Farm_11d4f255_i59r}}",
        binding: 'momPartList.momPartList_Farm',
        updateOn: 'blur',
        defaultI18nValue: '出产车间',
    })
    momPartList_MomPartList_Farm: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompCode',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_CompCode_70753c98_m2nh}}",
        binding: 'momPartList.momPartList_CompCode',
        updateOn: 'blur',
        defaultI18nValue: '零件编码',
    })
    momPartList_MomPartList_CompCode: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompName',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_CompName_9fef42db_u3u8}}",
        binding: 'momPartList.momPartList_CompName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
    })
    momPartList_MomPartList_CompName: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Mrl',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_Mrl_1549ad05_t56u}}",
        binding: 'momPartList.momPartList_Mrl',
        updateOn: 'blur',
        defaultI18nValue: '材料',
    })
    momPartList_MomPartList_Mrl: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_SingleWeight',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_SingleWeight_109b76e2_lxcv}}",
        binding: 'momPartList.momPartList_SingleWeight',
        updateOn: 'blur',
        defaultI18nValue: '单重',
    })
    momPartList_MomPartList_SingleWeight: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Diameter',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_Diameter_951667e3_y4hz}}",
        binding: 'momPartList.momPartList_Diameter',
        updateOn: 'blur',
        defaultI18nValue: '直径',
    })
    momPartList_MomPartList_Diameter: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_WallThick',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_WallThick_e71e7ed2_mcw8}}",
        binding: 'momPartList.momPartList_WallThick',
        updateOn: 'blur',
        defaultI18nValue: '壁厚',
    })
    momPartList_MomPartList_WallThick: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Len',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_Len_7e000ec0_t52d}}",
        binding: 'momPartList.momPartList_Len',
        updateOn: 'blur',
        defaultI18nValue: '长度',
    })
    momPartList_MomPartList_Len: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Width',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_Width_6267c4b6_xwnu}}",
        binding: 'momPartList.momPartList_Width',
        updateOn: 'blur',
        defaultI18nValue: '宽度',
    })
    momPartList_MomPartList_Width: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Height',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_Height_305a0e86_a15z}}",
        binding: 'momPartList.momPartList_Height',
        updateOn: 'blur',
        defaultI18nValue: '高度',
    })
    momPartList_MomPartList_Height: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_RouteLine',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_RouteLine_b3137644_xc2r}}",
        binding: 'momPartList.momPartList_RouteLine',
        updateOn: 'blur',
        defaultI18nValue: '工艺路线',
    })
    momPartList_MomPartList_RouteLine: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Thick',
        name: "{{externalcontainer_6689_inventoryinquiry_momPartList_MomPartList_Thick_37f538d0_8rfe}}",
        binding: 'momPartList.momPartList_Thick',
        updateOn: 'blur',
        defaultI18nValue: '厚度',
    })
    momPartList_MomPartList_Thick: FormControl;

    @NgFormControl({
        id: 'currentInventory',
        name: "{{externalcontainer_6689_inventoryinquiry_currentInventory_0e4f94a5_fb78}}",
        binding: 'currentInventory',
        updateOn: 'blur',
        defaultI18nValue: '当前库存',
    })
    currentInventory: FormControl;

}