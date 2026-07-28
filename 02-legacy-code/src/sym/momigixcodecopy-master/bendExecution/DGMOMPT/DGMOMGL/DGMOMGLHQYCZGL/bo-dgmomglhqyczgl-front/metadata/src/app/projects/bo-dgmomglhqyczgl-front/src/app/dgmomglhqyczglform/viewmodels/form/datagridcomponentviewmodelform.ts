
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '材质管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialPage',
        name: "{{momMaterialPage_620ab94d_lp3o}}",
        binding: 'momMaterialPage',
        updateOn: 'blur',
        defaultI18nValue: '材料分类',
    })
    momMaterialPage: FormControl;

    @NgFormControl({
        id: 'momMaterialType',
        name: "{{momMaterialType_4d70a2ae_6sx3}}",
        binding: 'momMaterialType',
        updateOn: 'change',
        defaultI18nValue: '材料类型',
    })
    momMaterialType: FormControl;

    @NgFormControl({
        id: 'momMaterialQuality',
        name: "{{momMaterialQuality_b40f269b_auta}}",
        binding: 'momMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momWorkshop.momWorkshop_MomFactoryName',
        name: "{{momWorkshop_MomWorkshop_MomFactoryName_b72c7f14_fb74}}",
        binding: 'momWorkshop.momWorkshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '所属车间',
    })
    momWorkshop_MomWorkshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momMark',
        name: "{{momMark_2afd6c61_zvxw}}",
        binding: 'momMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momMark: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_bcb22abf_rk54}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_bcb22abf_hxac}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_bcb22abf_wf91}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_bcb22abf_k47q}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momGroove',
        name: "{{momGroove_94049d89_60am}}",
        binding: 'momGroove',
        updateOn: 'blur',
        defaultI18nValue: '坡口',
    })
    momGroove: FormControl;

    @NgFormControl({
        id: 'momSpecifiCations',
        name: "{{momSpecifiCations_7740fc65_iglm}}",
        binding: 'momSpecifiCations',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momSpecifiCations: FormControl;

    @NgFormControl({
        id: 'momIsYDCheck',
        name: "{{momIsYDCheck_b4d35ac9_n5ij}}",
        binding: 'momIsYDCheck',
        updateOn: 'change',
        defaultI18nValue: '是否硬度检测',
    })
    momIsYDCheck: FormControl;

    @NgFormControl({
        id: 'momYTHMaterial',
        name: "{{momYTHMaterial_269c783f_47tj}}",
        binding: 'momYTHMaterial',
        updateOn: 'blur',
        defaultI18nValue: '一体化材质',
    })
    momYTHMaterial: FormControl;

}