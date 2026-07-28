
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '申领出入库信息',
    enableValidate: true
})

@Injectable()
export class Modalcontainer2114qthcrkwhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momNumber_576412d1_vxkm',
        name: "{{modalcontainer_2114_qthcrkwh_momNumber_576412d1_vxkm}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momDocumentTime_0a6e844b_jybw',
        name: "{{modalcontainer_2114_qthcrkwh_momDocumentTime_0a6e844b_jybw}}",
        binding: 'momDocumentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momDocumentTime: FormControl;

    @NgFormControl({
        id: 'momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28',
        name: "{{modalcontainer_2114_qthcrkwh_momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28}}",
        binding: 'momWarehouse.momWarehouse_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWarehouse_MomWarehouse_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momDocumentType_032e4038_rx05',
        name: "{{modalcontainer_2114_qthcrkwh_momDocumentType_032e4038_rx05}}",
        binding: 'momDocumentType',
        updateOn: 'change',
        defaultI18nValue: '单据类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momDocumentType: FormControl;

    @NgFormControl({
        id: 'momNotes_e4b70244_t22c',
        name: "{{modalcontainer_2114_qthcrkwh_momNotes_e4b70244_t22c}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momApplicant_3b98953c_3u1r',
        name: "{{modalcontainer_2114_qthcrkwh_momApplicant_3b98953c_3u1r}}",
        binding: 'momApplicant',
        updateOn: 'blur',
        defaultI18nValue: '申请人',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momApplicant: FormControl;

}