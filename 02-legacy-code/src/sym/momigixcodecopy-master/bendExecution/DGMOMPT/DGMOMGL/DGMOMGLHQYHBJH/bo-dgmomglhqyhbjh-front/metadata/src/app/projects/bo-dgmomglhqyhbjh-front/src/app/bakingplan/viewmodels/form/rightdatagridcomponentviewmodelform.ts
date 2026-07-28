
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '烘焙计划明细',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_abcfe1de_pkyf}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_ea82bf2e_8ip2}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '数量',
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momMaterialID.momMaterialID_MomMark',
        name: "{{momMaterialID_MomMaterialID_MomMark_2e03a651_g9jr}}",
        binding: 'momMaterialID.momMaterialID_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momMaterialID_MomMaterialID_MomMark: FormControl;

    @NgFormControl({
        id: 'momMaterialID.momMaterialID_MomSpecifications',
        name: "{{momMaterialID_MomMaterialID_MomSpecifications_f9e8c692_30sk}}",
        binding: 'momMaterialID.momMaterialID_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momMaterialID_MomMaterialID_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momMaterialID.momMaterialID_MomMaterialName',
        name: "{{momMaterialID_MomMaterialID_MomMaterialName_61e01e1b_vtkm}}",
        binding: 'momMaterialID.momMaterialID_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momMaterialID_MomMaterialID_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momMaterialID.momMaterialID_MomMaterialCode',
        name: "{{momMaterialID_MomMaterialID_MomMaterialCode_bc790af8_c7wp}}",
        binding: 'momMaterialID.momMaterialID_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    momMaterialID_MomMaterialID_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMaterialID.momMaterialID_MomUnit',
        name: "{{momMaterialID_MomMaterialID_MomUnit_3b750eea_9t2h}}",
        binding: 'momMaterialID.momMaterialID_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
    })
    momMaterialID_MomMaterialID_MomUnit: FormControl;

    @NgFormControl({
        id: 'momProductionOrderId.momProductionOrderId_momJobNumber',
        name: "{{momProductionOrderId_MomProductionOrderId_momJobNumber_cef10866_g8si}}",
        binding: 'momProductionOrderId.momProductionOrderId_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momProductionOrderId_MomProductionOrderId_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber',
        name: "{{momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_22065a43_50ua}}",
        binding: 'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momNetRequirement',
        name: "{{momNetRequirement_0f6668c3_kp6y}}",
        binding: 'momNetRequirement',
        updateOn: 'blur',
        defaultI18nValue: '净需求量',
    })
    momNetRequirement: FormControl;

}