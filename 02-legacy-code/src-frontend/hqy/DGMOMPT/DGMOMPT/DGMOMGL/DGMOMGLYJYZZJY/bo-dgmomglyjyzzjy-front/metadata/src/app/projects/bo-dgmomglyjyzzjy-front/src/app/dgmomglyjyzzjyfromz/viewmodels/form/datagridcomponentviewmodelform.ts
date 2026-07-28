
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '制造检验标准',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_152ed220_leb0}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_152ed220_2cpm}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_152ed220_3syj}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_152ed220_a3yx}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_54e623e7_qcj5}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momState',
        name: "{{momState_77384410_tdy4}}",
        binding: 'momState',
        updateOn: 'blur',
        defaultI18nValue: '状态',
    })
    momState: FormControl;

    @NgFormControl({
        id: 'momLevelSort',
        name: "{{momLevelSort_1dd33e2e_x7uo}}",
        binding: 'momLevelSort',
        updateOn: 'blur',
        defaultI18nValue: '标准分类',
    })
    momLevelSort: FormControl;

    @NgFormControl({
        id: 'momLLevelCode',
        name: "{{momLLevelCode_b497a20b_w05h}}",
        binding: 'momLLevelCode',
        updateOn: 'blur',
        defaultI18nValue: '标准编码',
    })
    momLLevelCode: FormControl;

    @NgFormControl({
        id: 'momLevelName',
        name: "{{momLevelName_ba711b38_kh5i}}",
        binding: 'momLevelName',
        updateOn: 'blur',
        defaultI18nValue: '标准名称',
    })
    momLevelName: FormControl;

    @NgFormControl({
        id: 'momLevelType',
        name: "{{momLevelType_33b60e28_txsn}}",
        binding: 'momLevelType',
        updateOn: 'blur',
        defaultI18nValue: '标准类型',
    })
    momLevelType: FormControl;

}