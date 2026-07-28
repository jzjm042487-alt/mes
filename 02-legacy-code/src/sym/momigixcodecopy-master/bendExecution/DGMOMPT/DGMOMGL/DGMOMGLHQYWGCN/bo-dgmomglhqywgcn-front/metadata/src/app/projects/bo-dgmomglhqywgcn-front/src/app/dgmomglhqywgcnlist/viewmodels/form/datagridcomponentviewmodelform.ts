
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '弯管产能',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_f4eaf5d9_jskw}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '7跨弯管头数(头/班)',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_e986bef9_pyqh}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_e986bef9_3zgi}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_e986bef9_g14h}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_e986bef9_sbuu}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momLineType',
        name: "{{momLineType_73b999e3_bz4q}}",
        binding: 'momLineType',
        updateOn: 'change',
        defaultI18nValue: '线别',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momLineType: FormControl;

    @NgFormControl({
        id: 'momRNumber',
        name: "{{momRNumber_1b58e7b9_o7i2}}",
        binding: 'momRNumber',
        updateOn: 'change',
        defaultI18nValue: 'R数量',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momRNumber: FormControl;

    @NgFormControl({
        id: 'momSingleProcessingTime',
        name: "{{momSingleProcessingTime_6caa2dd7_q57v}}",
        binding: 'momSingleProcessingTime',
        updateOn: 'blur',
        defaultI18nValue: '单头加工时长',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momSingleProcessingTime: FormControl;

    @NgFormControl({
        id: 'momBJSCtype.momBJSCtype_MomPartType',
        name: "{{momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_fnr1}}",
        binding: 'momBJSCtype.momBJSCtype_MomPartType',
        updateOn: 'blur',
        defaultI18nValue: '部件类型',
    })
    momBJSCtype_MomBJSCtype_MomPartType: FormControl;

    @NgFormControl({
        id: 'workshopCode',
        name: "{{workshopCode_6b99f2bf_77bb}}",
        binding: 'workshopCode',
        updateOn: 'change',
        defaultI18nValue: '车间编码',
    })
    workshopCode: FormControl;

    @NgFormControl({
        id: 'bendMachineEquipment',
        name: "{{bendMachineEquipment_3ade5dbc_ktzq}}",
        binding: 'bendMachineEquipment',
        updateOn: 'blur',
        defaultI18nValue: '弯管机设备',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    bendMachineEquipment: FormControl;

    @NgFormControl({
        id: 'maxWallThick',
        name: "{{maxWallThick_78625e8c_vjx8}}",
        binding: 'maxWallThick',
        updateOn: 'blur',
        defaultI18nValue: '最高壁厚范围',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    maxWallThick: FormControl;

    @NgFormControl({
        id: 'minWallThick',
        name: "{{minWallThick_a538c0ac_ddja}}",
        binding: 'minWallThick',
        updateOn: 'blur',
        defaultI18nValue: '最低壁厚范围',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    minWallThick: FormControl;

    @NgFormControl({
        id: 'minWallThickComparator',
        name: "{{minWallThickComparator_ec3fe157_lt4p}}",
        binding: 'minWallThickComparator',
        updateOn: 'change',
        defaultI18nValue: '壁厚最小值比较符',
    })
    minWallThickComparator: FormControl;

    @NgFormControl({
        id: 'maxWallThickComparator',
        name: "{{maxWallThickComparator_ee6d6092_mxbh}}",
        binding: 'maxWallThickComparator',
        updateOn: 'change',
        defaultI18nValue: '壁厚最大值比较符',
    })
    maxWallThickComparator: FormControl;

}