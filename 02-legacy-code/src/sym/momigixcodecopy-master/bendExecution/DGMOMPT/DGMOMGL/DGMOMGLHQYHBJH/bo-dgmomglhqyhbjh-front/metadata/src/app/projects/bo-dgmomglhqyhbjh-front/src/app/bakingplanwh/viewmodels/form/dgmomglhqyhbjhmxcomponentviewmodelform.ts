
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '烘焙计划明细',
    enableValidate: true
})

@Injectable()
export class DgmomglhqyhbjhmxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_f74c7a92_9wlg}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_bfbff178_ssz6}}",
        binding: 'momNumber',
        updateOn: 'blur',
        valueChanged: 'momNumberFieldValueChanged',
        defaultI18nValue: '数量',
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
        id: 'momMaterialID.momMaterialID_MomMark',
        name: "{{momMaterialID_MomMaterialID_MomMark_270eebf1_56xd}}",
        binding: 'momMaterialID.momMaterialID_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialID_MomMaterialID_MomMark: FormControl;

    @NgFormControl({
        id: 'momMaterialID.momMaterialID_MomSpecifications',
        name: "{{momMaterialID_MomMaterialID_MomSpecifications_5fb6bcae_y2lj}}",
        binding: 'momMaterialID.momMaterialID_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialID_MomMaterialID_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momMaterialID.momMaterialID_MomMaterialName',
        name: "{{momMaterialID_MomMaterialID_MomMaterialName_064b5b46_qpa5}}",
        binding: 'momMaterialID.momMaterialID_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialID_MomMaterialID_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momMaterialID.momMaterialID_MomMaterialCode',
        name: "{{momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_wefo}}",
        binding: 'momMaterialID.momMaterialID_MomMaterialCode',
        updateOn: 'blur',
        valueChanged: 'dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2',
        defaultI18nValue: '物料编码',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momMaterialID_MomMaterialID_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMaterialID.momMaterialID_MomUnit',
        name: "{{momMaterialID_MomMaterialID_MomUnit_23282024_9v80}}",
        binding: 'momMaterialID.momMaterialID_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialID_MomMaterialID_MomUnit: FormControl;

    @NgFormControl({
        id: 'momAvailableStock',
        name: "{{momAvailableStock_5bfc32f1_st7f}}",
        binding: 'momAvailableStock',
        updateOn: 'blur',
        defaultI18nValue: '通用料数量',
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
    momAvailableStock: FormControl;

    @NgFormControl({
        id: 'momProductionOrderId.momProductionOrderId_momJobNumber',
        name: "{{momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_lquh}}",
        binding: 'momProductionOrderId.momProductionOrderId_momJobNumber',
        updateOn: 'blur',
        valueChanged: 'dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2',
        defaultI18nValue: '工号',
    })
    momProductionOrderId_MomProductionOrderId_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber',
        name: "{{momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_b16fe1be_k29h}}",
        binding: 'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momBakedInventory',
        name: "{{momBakedInventory_3e2c8f6d_phis}}",
        binding: 'momBakedInventory',
        updateOn: 'blur',
        defaultI18nValue: '已烘焙库存',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBakedInventory: FormControl;

    @NgFormControl({
        id: 'momNetRequirement',
        name: "{{momNetRequirement_745cff48_4rlt}}",
        binding: 'momNetRequirement',
        updateOn: 'blur',
        defaultI18nValue: '净需求量',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momNetRequirement: FormControl;

    @NgFormControl({
        id: 'dedicatedQuantity',
        name: "{{dedicatedQuantity_ff00d37d_3snv}}",
        binding: 'dedicatedQuantity',
        updateOn: 'blur',
        defaultI18nValue: '专用料数量',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    dedicatedQuantity: FormControl;

}