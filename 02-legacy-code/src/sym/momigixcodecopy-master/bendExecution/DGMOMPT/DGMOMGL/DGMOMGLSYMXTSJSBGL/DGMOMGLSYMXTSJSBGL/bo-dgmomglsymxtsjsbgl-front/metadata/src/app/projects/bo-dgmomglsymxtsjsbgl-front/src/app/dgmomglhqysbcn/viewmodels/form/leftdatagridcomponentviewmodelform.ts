
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '设备台账',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momEquipmentNumber',
        name: "{{momEquipmentNumber_3c151454_2lfl}}",
        binding: 'momEquipmentNumber',
        updateOn: 'blur',
        defaultI18nValue: '设备编号',
    })
    momEquipmentNumber: FormControl;

    @NgFormControl({
        id: 'momEquipmentName',
        name: "{{momEquipmentName_4161c993_sxr9}}",
        binding: 'momEquipmentName',
        updateOn: 'blur',
        defaultI18nValue: '设备名称',
    })
    momEquipmentName: FormControl;

    @NgFormControl({
        id: 'momSpecificationModel',
        name: "{{momSpecificationModel_58357a19_q5zw}}",
        binding: 'momSpecificationModel',
        updateOn: 'blur',
        defaultI18nValue: '规格型号',
    })
    momSpecificationModel: FormControl;

    @NgFormControl({
        id: 'momTypeNumber',
        name: "{{momTypeNumber_0611786e_x8ap}}",
        binding: 'momTypeNumber',
        updateOn: 'blur',
        defaultI18nValue: '类型编号',
    })
    momTypeNumber: FormControl;

    @NgFormControl({
        id: 'momTypeName',
        name: "{{momTypeName_3759d9ae_tswt}}",
        binding: 'momTypeName',
        updateOn: 'blur',
        defaultI18nValue: '类型名称',
    })
    momTypeName: FormControl;

    @NgFormControl({
        id: 'momEquipmentPrimarySecondary',
        name: "{{momEquipmentPrimarySecondary_7a9238c9_mf6m}}",
        binding: 'momEquipmentPrimarySecondary',
        updateOn: 'blur',
        defaultI18nValue: '设备主次',
    })
    momEquipmentPrimarySecondary: FormControl;

    @NgFormControl({
        id: 'momFunctionLocation',
        name: "{{momFunctionLocation_973b16de_0cvj}}",
        binding: 'momFunctionLocation',
        updateOn: 'blur',
        defaultI18nValue: '功能位置',
    })
    momFunctionLocation: FormControl;

    @NgFormControl({
        id: 'momInstallationLocation',
        name: "{{momInstallationLocation_cba91122_zrbn}}",
        binding: 'momInstallationLocation',
        updateOn: 'blur',
        defaultI18nValue: '安装地点',
    })
    momInstallationLocation: FormControl;

    @NgFormControl({
        id: 'momDepartmentCharge',
        name: "{{momDepartmentCharge_65fb3671_1k1e}}",
        binding: 'momDepartmentCharge',
        updateOn: 'blur',
        defaultI18nValue: '分管部门',
    })
    momDepartmentCharge: FormControl;

    @NgFormControl({
        id: 'momSupplier',
        name: "{{momSupplier_e6725ebf_izs4}}",
        binding: 'momSupplier',
        updateOn: 'blur',
        defaultI18nValue: '供货商',
    })
    momSupplier: FormControl;

    @NgFormControl({
        id: 'momWorkshop.momWorkshop_MomFactoryName',
        name: "{{momWorkshop_MomWorkshop_MomFactoryName_b9c2ba6f_jrj0}}",
        binding: 'momWorkshop.momWorkshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '所属车间',
    })
    momWorkshop_MomWorkshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momproductionine.momproductionine_MomLineName',
        name: "{{momproductionine_Momproductionine_MomLineName_dc80140e_xz72}}",
        binding: 'momproductionine.momproductionine_MomLineName',
        updateOn: 'blur',
        defaultI18nValue: '所属产线',
    })
    momproductionine_Momproductionine_MomLineName: FormControl;

}