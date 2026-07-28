
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件领用vo',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCode',
        name: "{{momCode_ff62fdc7_lqln}}",
        binding: 'momCode',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCode: FormControl;

    @NgFormControl({
        id: 'momDistributionStatus',
        name: "{{momDistributionStatus_35973ec2_uais}}",
        binding: 'momDistributionStatus',
        updateOn: 'change',
        defaultI18nValue: '发放状态',
    })
    momDistributionStatus: FormControl;

    @NgFormControl({
        id: 'momJobNumber',
        name: "{{momJobNumber_924614c6_irrk}}",
        binding: 'momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momJobNumber: FormControl;

    @NgFormControl({
        id: 'momPartDrawingNumber',
        name: "{{momPartDrawingNumber_282ab519_vnp1}}",
        binding: 'momPartDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momSeqNo',
        name: "{{momSeqNo_ff802ea7_5u47}}",
        binding: 'momSeqNo',
        updateOn: 'blur',
        defaultI18nValue: '序号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momSeqNo: FormControl;

    @NgFormControl({
        id: 'momComponentDrawingNo',
        name: "{{momComponentDrawingNo_d0cc548b_1zy6}}",
        binding: 'momComponentDrawingNo',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momComponentDrawingNo: FormControl;

    @NgFormControl({
        id: 'momComponentName',
        name: "{{momComponentName_2ce5bb49_1esa}}",
        binding: 'momComponentName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momComponentName: FormControl;

    @NgFormControl({
        id: 'momMrl',
        name: "{{momMrl_85d21e3b_eavl}}",
        binding: 'momMrl',
        updateOn: 'blur',
        defaultI18nValue: '材质',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMrl: FormControl;

    @NgFormControl({
        id: 'momSpecifications',
        name: "{{momSpecifications_592cb150_3cvt}}",
        binding: 'momSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momSpecifications: FormControl;

    @NgFormControl({
        id: 'momApplyer',
        name: "{{momApplyer_c0762176_eoot}}",
        binding: 'momApplyer',
        updateOn: 'blur',
        defaultI18nValue: '申请人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momApplyer: FormControl;

    @NgFormControl({
        id: 'momApplyTime',
        name: "{{momApplyTime_2c4e85c9_h6u7}}",
        binding: 'momApplyTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '申请时间',
    })
    momApplyTime: FormControl;

    @NgFormControl({
        id: 'momApplyNumber',
        name: "{{momApplyNumber_26e7a2fd_mg5a}}",
        binding: 'momApplyNumber',
        updateOn: 'blur',
        defaultI18nValue: '申请数量',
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
    momApplyNumber: FormControl;

    @NgFormControl({
        id: 'momReservoirArea',
        name: "{{momReservoirArea_679dcba7_8cgm}}",
        binding: 'momReservoirArea',
        updateOn: 'blur',
        defaultI18nValue: '库区',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReservoirArea: FormControl;

    @NgFormControl({
        id: 'momInventory',
        name: "{{momInventory_fce8dd6b_bl34}}",
        binding: 'momInventory',
        updateOn: 'blur',
        defaultI18nValue: '零件库存',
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
    momInventory: FormControl;

    @NgFormControl({
        id: 'momWarehouse',
        name: "{{momWarehouse_8db7df9c_8tfj}}",
        binding: 'momWarehouse',
        updateOn: 'blur',
        defaultI18nValue: '仓库',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWarehouse: FormControl;

    @NgFormControl({
        id: 'momGrantNumber',
        name: "{{momGrantNumber_37307266_erdo}}",
        binding: 'momGrantNumber',
        updateOn: 'blur',
        defaultI18nValue: '发放数量',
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
    momGrantNumber: FormControl;

    @NgFormControl({
        id: 'momHasGrantNumber',
        name: "{{momHasGrantNumber_c6423a99_j9oo}}",
        binding: 'momHasGrantNumber',
        updateOn: 'blur',
        defaultI18nValue: '已发放数量',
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
    momHasGrantNumber: FormControl;

    @NgFormControl({
        id: 'momGoodsalLocation',
        name: "{{momGoodsalLocation_5aced33a_nde5}}",
        binding: 'momGoodsalLocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momGoodsalLocation: FormControl;

}