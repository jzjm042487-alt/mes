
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
export class Externalcontainer2055spaceinventoryDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        name: "{{externalcontainer_2055_spaceinventory_momWarehouseId_MomWarehouseId_MomWarehouseName_229861ac_vn0e}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{externalcontainer_2055_spaceinventory_momReservoirArea_MomReservoirArea_MomReservoirAreaName_90ed12d0_aczy}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{externalcontainer_2055_spaceinventory_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_07f156ba_xo5t}}",
        binding: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momJobNumber',
        name: "{{externalcontainer_2055_spaceinventory_momProductionPlan_MomProductionPlan_momJobNumber_92ab420d_5ia1}}",
        binding: 'momProductionPlan.momProductionPlan_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momProductionPlan_MomProductionPlan_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        name: "{{externalcontainer_2055_spaceinventory_momProductionPlan_MomProductionPlan_momPartsDrawingNumber_25be7e0f_fgrm}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Drawing',
        name: "{{externalcontainer_2055_spaceinventory_momPartList_MomPartList_Drawing_65bb48d7_nrii}}",
        binding: 'momPartList.momPartList_Drawing',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    momPartList_MomPartList_Drawing: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompCode',
        name: "{{externalcontainer_2055_spaceinventory_momPartList_MomPartList_CompCode_4d91eedb_ps1p}}",
        binding: 'momPartList.momPartList_CompCode',
        updateOn: 'blur',
        defaultI18nValue: '零件编码',
    })
    momPartList_MomPartList_CompCode: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompName',
        name: "{{externalcontainer_2055_spaceinventory_momPartList_MomPartList_CompName_12dae13d_a9b8}}",
        binding: 'momPartList.momPartList_CompName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
    })
    momPartList_MomPartList_CompName: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Mrl',
        name: "{{externalcontainer_2055_spaceinventory_momPartList_MomPartList_Mrl_75239981_61vn}}",
        binding: 'momPartList.momPartList_Mrl',
        updateOn: 'blur',
        defaultI18nValue: '材料',
    })
    momPartList_MomPartList_Mrl: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_SingleWeight',
        name: "{{externalcontainer_2055_spaceinventory_momPartList_MomPartList_SingleWeight_693e3a60_e1qj}}",
        binding: 'momPartList.momPartList_SingleWeight',
        updateOn: 'blur',
        defaultI18nValue: '单重',
    })
    momPartList_MomPartList_SingleWeight: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Diameter',
        name: "{{externalcontainer_2055_spaceinventory_momPartList_MomPartList_Diameter_521528ff_etak}}",
        binding: 'momPartList.momPartList_Diameter',
        updateOn: 'blur',
        defaultI18nValue: '直径',
    })
    momPartList_MomPartList_Diameter: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_WallThick',
        name: "{{externalcontainer_2055_spaceinventory_momPartList_MomPartList_WallThick_b2c8bb36_k3xn}}",
        binding: 'momPartList.momPartList_WallThick',
        updateOn: 'blur',
        defaultI18nValue: '壁厚',
    })
    momPartList_MomPartList_WallThick: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Len',
        name: "{{externalcontainer_2055_spaceinventory_momPartList_MomPartList_Len_b398cfc7_w72p}}",
        binding: 'momPartList.momPartList_Len',
        updateOn: 'blur',
        defaultI18nValue: '长度',
    })
    momPartList_MomPartList_Len: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Width',
        name: "{{externalcontainer_2055_spaceinventory_momPartList_MomPartList_Width_deb17f70_sl90}}",
        binding: 'momPartList.momPartList_Width',
        updateOn: 'blur',
        defaultI18nValue: '宽度',
    })
    momPartList_MomPartList_Width: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Height',
        name: "{{externalcontainer_2055_spaceinventory_momPartList_MomPartList_Height_9d02e229_z55q}}",
        binding: 'momPartList.momPartList_Height',
        updateOn: 'blur',
        defaultI18nValue: '高度',
    })
    momPartList_MomPartList_Height: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Thick',
        name: "{{externalcontainer_2055_spaceinventory_momPartList_MomPartList_Thick_4b0eb134_b8tq}}",
        binding: 'momPartList.momPartList_Thick',
        updateOn: 'blur',
        defaultI18nValue: '厚度',
    })
    momPartList_MomPartList_Thick: FormControl;

    @NgFormControl({
        id: 'momBoxNo',
        name: "{{externalcontainer_2055_spaceinventory_momBoxNo_b5eb28da_ykxf}}",
        binding: 'momBoxNo',
        updateOn: 'blur',
        defaultI18nValue: '箱号',
    })
    momBoxNo: FormControl;

    @NgFormControl({
        id: 'currentInventory',
        name: "{{externalcontainer_2055_spaceinventory_currentInventory_5ae4918d_f5nb}}",
        binding: 'currentInventory',
        updateOn: 'blur',
        defaultI18nValue: '当前·库存',
    })
    currentInventory: FormControl;

}