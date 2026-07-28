
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '实动工时配置明细',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'process.process_MomProcessName',
        name: "{{process_Process_MomProcessName_5e3c4d23_6phw}}",
        binding: 'process.process_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    process_Process_MomProcessName: FormControl;

    @NgFormControl({
        id: 'process.process_MomProcessCode',
        name: "{{process_Process_MomProcessCode_acc94e03_1ue7}}",
        binding: 'process.process_MomProcessCode',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
    })
    process_Process_MomProcessCode: FormControl;

    @NgFormControl({
        id: 'process.process_MomProcessContent',
        name: "{{process_Process_MomProcessContent_7f52bb7c_2p8v}}",
        binding: 'process.process_MomProcessContent',
        updateOn: 'blur',
        defaultI18nValue: '工序内容',
    })
    process_Process_MomProcessContent: FormControl;

    @NgFormControl({
        id: 'coefficient1',
        name: "{{coefficient1_69265b9b_vevd}}",
        binding: 'coefficient1',
        updateOn: 'blur',
        defaultI18nValue: '系数1',
    })
    coefficient1: FormControl;

    @NgFormControl({
        id: 'coefficient2',
        name: "{{coefficient2_4e1781eb_cqfs}}",
        binding: 'coefficient2',
        updateOn: 'blur',
        defaultI18nValue: '系数2',
    })
    coefficient2: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_d6273fe7_d7rl}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_d6273fe7_7vtw}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_d6273fe7_mkgy}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_d6273fe7_4av8}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

}