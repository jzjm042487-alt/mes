
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工具工装出入库明细表',
    enableValidate: true
})

@Injectable()
export class DgmomglsymgjgzcrkmxbComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momDistributionStatus',
        name: "{{momDistributionStatus_b43bf692_bmt8}}",
        binding: 'momDistributionStatus',
        updateOn: 'blur',
        defaultI18nValue: '发放状态',
    })
    momDistributionStatus: FormControl;

    @NgFormControl({
        id: 'momDistributionNumber',
        name: "{{momDistributionNumber_aa6ac8c2_2yfa}}",
        binding: 'momDistributionNumber',
        updateOn: 'blur',
        defaultI18nValue: '发放数量',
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
    momDistributionNumber: FormControl;

    @NgFormControl({
        id: 'momAssignmentGroup',
        name: "{{momAssignmentGroup_061d134a_8wlc}}",
        binding: 'momAssignmentGroup',
        updateOn: 'blur',
        defaultI18nValue: '申领班组',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momAssignmentGroup: FormControl;

    @NgFormControl({
        id: 'momApplicant',
        name: "{{momApplicant_fb580753_39hk}}",
        binding: 'momApplicant',
        updateOn: 'blur',
        defaultI18nValue: '申请人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momApplicant: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomMaterialCode',
        name: "{{momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_ujx6}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码/图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomMaterialName',
        name: "{{momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_adqy}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomMaterialType',
        name: "{{momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_frpw}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialType',
        updateOn: 'blur',
        defaultI18nValue: '物料类型',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomMaterialType: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomModelNumber',
        name: "{{momToolinaId_MomToolinaId_MomModelNumber_2162e35b_oj8e}}",
        binding: 'momToolinaId.momToolinaId_MomModelNumber',
        updateOn: 'blur',
        defaultI18nValue: '型号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomModelNumber: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomSpecification',
        name: "{{momToolinaId_MomToolinaId_MomSpecification_d6857d8e_vxjz}}",
        binding: 'momToolinaId.momToolinaId_MomSpecification',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomSpecification: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomType',
        name: "{{momToolinaId_MomToolinaId_MomType_500fc48f_swop}}",
        binding: 'momToolinaId.momToolinaId_MomType',
        updateOn: 'blur',
        defaultI18nValue: '分类',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomType: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomUnit',
        name: "{{momToolinaId_MomToolinaId_MomUnit_17e96ad9_4l2c}}",
        binding: 'momToolinaId.momToolinaId_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomUnit: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_c054a830_r6u0}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '数量',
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
    momNumber: FormControl;

    @NgFormControl({
        id: 'momGJKCId.momGJKCId_MomPhysicalInventory',
        name: "{{momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_hcoi}}",
        binding: 'momGJKCId.momGJKCId_MomPhysicalInventory',
        updateOn: 'blur',
        defaultI18nValue: '实物库存',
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
    momGJKCId_MomGJKCId_MomPhysicalInventory: FormControl;

}