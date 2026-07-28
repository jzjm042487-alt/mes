
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '出库转跨任务',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momState',
        name: "{{momState_9c3953b2_9dy2}}",
        binding: 'momState',
        updateOn: 'change',
        defaultI18nValue: '任务状态，0:未完成,1:完成',
    })
    momState: FormControl;

    @NgFormControl({
        id: 'stops',
        name: "{{stops_09fa0082_zoh1}}",
        binding: 'stops',
        updateOn: 'blur',
        defaultI18nValue: '停靠点(南:A,B)(北:B)',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    stops: FormControl;

    @NgFormControl({
        id: 'partNo',
        name: "{{partNo_37919d12_227g}}",
        binding: 'partNo',
        updateOn: 'blur',
        defaultI18nValue: '工号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    partNo: FormControl;

    @NgFormControl({
        id: 'partDrawingNo',
        name: "{{partDrawingNo_ca1b7332_r8jk}}",
        binding: 'partDrawingNo',
        updateOn: 'blur',
        defaultI18nValue: '部件号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    partDrawingNo: FormControl;

    @NgFormControl({
        id: 'materialQuality',
        name: "{{materialQuality_43e15105_2mqh}}",
        binding: 'materialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    materialQuality: FormControl;

    @NgFormControl({
        id: 'outsideDiameter',
        name: "{{outsideDiameter_20ac17de_ao6m}}",
        binding: 'outsideDiameter',
        updateOn: 'blur',
        defaultI18nValue: '外径',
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
    outsideDiameter: FormControl;

    @NgFormControl({
        id: 'wallThickness',
        name: "{{wallThickness_84218489_diqz}}",
        binding: 'wallThickness',
        updateOn: 'blur',
        defaultI18nValue: '壁厚',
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
    wallThickness: FormControl;

    @NgFormControl({
        id: 'materialLength',
        name: "{{materialLength_68b7640e_48zb}}",
        binding: 'materialLength',
        updateOn: 'blur',
        defaultI18nValue: '理论长度 mm',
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
    materialLength: FormControl;

    @NgFormControl({
        id: 'materialReallength',
        name: "{{materialReallength_7cd24fe6_qkzy}}",
        binding: 'materialReallength',
        updateOn: 'blur',
        defaultI18nValue: '实际长度 mm',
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
    materialReallength: FormControl;

    @NgFormControl({
        id: 'splicing',
        name: "{{splicing_7730fe5e_1rdy}}",
        binding: 'splicing',
        updateOn: 'blur',
        defaultI18nValue: '接长形式',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    splicing: FormControl;

    @NgFormControl({
        id: 'boove1',
        name: "{{boove1_1985935d_wgeh}}",
        binding: 'boove1',
        updateOn: 'blur',
        defaultI18nValue: '坡口(左:0，1)',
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
    boove1: FormControl;

    @NgFormControl({
        id: 'boove2',
        name: "{{boove2_358ebf2a_9f23}}",
        binding: 'boove2',
        updateOn: 'blur',
        defaultI18nValue: '坡口(右:0，1)',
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
    boove2: FormControl;

    @NgFormControl({
        id: 'materialNumber',
        name: "{{materialNumber_c8c8dded_wo71}}",
        binding: 'materialNumber',
        updateOn: 'blur',
        defaultI18nValue: '管子数量',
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
    materialNumber: FormControl;

    @NgFormControl({
        id: 'demandQty',
        name: "{{demandQty_242bd660_z15v}}",
        binding: 'demandQty',
        updateOn: 'blur',
        defaultI18nValue: '需求数量',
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
    demandQty: FormControl;

    @NgFormControl({
        id: 'returnQty',
        name: "{{returnQty_ffca2c36_3drw}}",
        binding: 'returnQty',
        updateOn: 'blur',
        defaultI18nValue: '返库数',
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
    returnQty: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_a4c859c6_f6sq}}",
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
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_a4c859c6_5xuk}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_a4c859c6_o0mk}}",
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
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_a4c859c6_cum7}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momArrivalStatus',
        name: "{{momArrivalStatus_25e2c4ec_7eg7}}",
        binding: 'momArrivalStatus',
        updateOn: 'change',
        defaultI18nValue: '到达状态',
    })
    momArrivalStatus: FormControl;

}