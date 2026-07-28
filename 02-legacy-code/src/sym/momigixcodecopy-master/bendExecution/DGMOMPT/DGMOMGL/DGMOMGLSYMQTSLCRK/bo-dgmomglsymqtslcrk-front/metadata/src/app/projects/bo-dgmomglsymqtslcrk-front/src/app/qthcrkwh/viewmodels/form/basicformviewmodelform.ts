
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
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momNumber_576412d1_vxkm',
        name: "{{momNumber_576412d1_vxkm}}",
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
        name: "{{momDocumentTime_0a6e844b_jybw}}",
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
        name: "{{momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28}}",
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
        name: "{{momDocumentType_032e4038_rx05}}",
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
        name: "{{momNotes_e4b70244_t22c}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momApplicant_3b98953c_3u1r',
        name: "{{momApplicant_3b98953c_3u1r}}",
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