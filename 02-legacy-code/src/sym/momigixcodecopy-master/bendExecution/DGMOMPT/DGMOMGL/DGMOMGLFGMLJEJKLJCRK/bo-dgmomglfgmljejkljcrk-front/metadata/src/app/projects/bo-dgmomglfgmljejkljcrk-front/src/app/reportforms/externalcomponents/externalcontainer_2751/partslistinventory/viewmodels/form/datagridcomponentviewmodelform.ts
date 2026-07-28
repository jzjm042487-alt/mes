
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
export class Externalcontainer2751partslistinventoryDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPartList.momPartList_Drawing',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_Drawing_39636742_0y0l}}",
        binding: 'momPartList.momPartList_Drawing',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    momPartList_MomPartList_Drawing: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompName',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_CompName_781b09eb_40mk}}",
        binding: 'momPartList.momPartList_CompName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
    })
    momPartList_MomPartList_CompName: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Mrl',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_Mrl_6af72e3b_s9xz}}",
        binding: 'momPartList.momPartList_Mrl',
        updateOn: 'blur',
        defaultI18nValue: '材料',
    })
    momPartList_MomPartList_Mrl: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_SingleWeight',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_SingleWeight_bdd89b50_gxyv}}",
        binding: 'momPartList.momPartList_SingleWeight',
        updateOn: 'blur',
        defaultI18nValue: '单重',
    })
    momPartList_MomPartList_SingleWeight: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Diameter',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_Diameter_43c9b123_8ha2}}",
        binding: 'momPartList.momPartList_Diameter',
        updateOn: 'blur',
        defaultI18nValue: '直径',
    })
    momPartList_MomPartList_Diameter: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_WallThick',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_WallThick_9a14b467_wdep}}",
        binding: 'momPartList.momPartList_WallThick',
        updateOn: 'blur',
        defaultI18nValue: '壁厚',
    })
    momPartList_MomPartList_WallThick: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Len',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_Len_331d9112_4w6j}}",
        binding: 'momPartList.momPartList_Len',
        updateOn: 'blur',
        defaultI18nValue: '长度',
    })
    momPartList_MomPartList_Len: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Width',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_Width_b445c246_okmv}}",
        binding: 'momPartList.momPartList_Width',
        updateOn: 'blur',
        defaultI18nValue: '宽度',
    })
    momPartList_MomPartList_Width: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Height',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_Height_142340b4_hcdz}}",
        binding: 'momPartList.momPartList_Height',
        updateOn: 'blur',
        defaultI18nValue: '高度',
    })
    momPartList_MomPartList_Height: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_BlankSize',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_BlankSize_4d56114a_dz10}}",
        binding: 'momPartList.momPartList_BlankSize',
        updateOn: 'blur',
        defaultI18nValue: '下料尺寸',
    })
    momPartList_MomPartList_BlankSize: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_RouteLine',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_RouteLine_9a5187aa_v2nw}}",
        binding: 'momPartList.momPartList_RouteLine',
        updateOn: 'blur',
        defaultI18nValue: '工艺路线',
    })
    momPartList_MomPartList_RouteLine: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Thick',
        name: "{{externalcontainer_2751_partslistinventory_momPartList_MomPartList_Thick_451c6bfa_cbcm}}",
        binding: 'momPartList.momPartList_Thick',
        updateOn: 'blur',
        defaultI18nValue: '厚度',
    })
    momPartList_MomPartList_Thick: FormControl;

    @NgFormControl({
        id: 'momCurrentInventory',
        name: "{{externalcontainer_2751_partslistinventory_momCurrentInventory_528649a4_g70n}}",
        binding: 'momCurrentInventory',
        updateOn: 'blur',
        defaultI18nValue: '当前库存',
    })
    momCurrentInventory: FormControl;

}