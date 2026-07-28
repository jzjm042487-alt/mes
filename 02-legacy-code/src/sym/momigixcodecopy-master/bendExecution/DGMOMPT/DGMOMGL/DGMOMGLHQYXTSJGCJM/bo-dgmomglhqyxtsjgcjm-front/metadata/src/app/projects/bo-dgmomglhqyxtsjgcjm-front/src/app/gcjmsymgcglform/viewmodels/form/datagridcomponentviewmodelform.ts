
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工厂管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momFactoryCode',
        name: "{{momFactoryCode_80ea663a_kbed}}",
        binding: 'momFactoryCode',
        updateOn: 'blur',
        defaultI18nValue: '工厂编码',
    })
    momFactoryCode: FormControl;

    @NgFormControl({
        id: 'momFactoryName',
        name: "{{momFactoryName_eaa336fb_vmmm}}",
        binding: 'momFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
    })
    momFactoryName: FormControl;

    @NgFormControl({
        id: 'momFactoryShortName',
        name: "{{momFactoryShortName_bdd12694_ja26}}",
        binding: 'momFactoryShortName',
        updateOn: 'blur',
        defaultI18nValue: '工厂短名',
    })
    momFactoryShortName: FormControl;

    @NgFormControl({
        id: 'momFactoryType',
        name: "{{momFactoryType_6619f745_9zqs}}",
        binding: 'momFactoryType',
        updateOn: 'blur',
        defaultI18nValue: '工厂类型',
    })
    momFactoryType: FormControl;

    @NgFormControl({
        id: 'momFactoryAddress',
        name: "{{momFactoryAddress_c9a09504_wlz0}}",
        binding: 'momFactoryAddress',
        updateOn: 'blur',
        defaultI18nValue: '工厂地址',
    })
    momFactoryAddress: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_8607de22_se7e}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_8607de22_9b2j}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_8607de22_36g9}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_8607de22_1uyc}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'associatedArea.associatedArea_MomBaseName',
        name: "{{associatedArea_AssociatedArea_MomBaseName_23fb2c52_l0vs}}",
        binding: 'associatedArea.associatedArea_MomBaseName',
        updateOn: 'blur',
        defaultI18nValue: '所属基地',
    })
    associatedArea_AssociatedArea_MomBaseName: FormControl;

}