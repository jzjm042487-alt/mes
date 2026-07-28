
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '厂区管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPlantCode',
        name: "{{momPlantCode_b19615ad_y0ms}}",
        binding: 'momPlantCode',
        updateOn: 'blur',
        defaultI18nValue: '厂区编码',
    })
    momPlantCode: FormControl;

    @NgFormControl({
        id: 'momPlantName',
        name: "{{momPlantName_81bf94ae_io2w}}",
        binding: 'momPlantName',
        updateOn: 'blur',
        defaultI18nValue: '厂区名称',
    })
    momPlantName: FormControl;

    @NgFormControl({
        id: 'momPlantType',
        name: "{{momPlantType_487865c3_xflg}}",
        binding: 'momPlantType',
        updateOn: 'blur',
        defaultI18nValue: '厂区类型',
    })
    momPlantType: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_be2dd53c_ad8p}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_be2dd53c_74c9}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_be2dd53c_gc0j}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_be2dd53c_l0n2}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momAssociatedFactory.momAssociatedFactory_MomFactoryName',
        name: "{{momAssociatedFactory_MomAssociatedFactory_MomFactoryName_b429dfef_tga9}}",
        binding: 'momAssociatedFactory.momAssociatedFactory_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '所属工厂',
    })
    momAssociatedFactory_MomAssociatedFactory_MomFactoryName: FormControl;

}