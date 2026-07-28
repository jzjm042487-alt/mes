
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '移库任务明细',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momBasicData.momBasicData_MomMaterialName',
        name: "{{momBasicData_MomBasicData_MomMaterialName_fffd9db0_09y9}}",
        binding: 'momBasicData.momBasicData_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momBasicData_MomBasicData_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momBasicData.momBasicData_MomMaterialCode',
        name: "{{momBasicData_MomBasicData_MomMaterialCode_c6cbe88a_s47q}}",
        binding: 'momBasicData.momBasicData_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    momBasicData_MomBasicData_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momBasicData.momBasicData_MomMark',
        name: "{{momBasicData_MomBasicData_MomMark_45fc3fcb_xixh}}",
        binding: 'momBasicData.momBasicData_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momBasicData_MomBasicData_MomMark: FormControl;

    @NgFormControl({
        id: 'momBasicData.momBasicData_MomSpecifications',
        name: "{{momBasicData_MomBasicData_MomSpecifications_ffabdf3e_ze6j}}",
        binding: 'momBasicData.momBasicData_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momBasicData_MomBasicData_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_c3ed014d_sjn6}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '数量',
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momTansferTime',
        name: "{{momTansferTime_f551748f_g5rl}}",
        binding: 'momTansferTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '操作时间',
    })
    momTansferTime: FormControl;

    @NgFormControl({
        id: 'momlnventory.momlnventory_MomMaterialId_MomPeriodValidity',
        name: "{{momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_d477e109_sg3u}}",
        binding: 'momlnventory.momlnventory_MomMaterialId_MomPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momProductionOrderId.momProductionOrderId_momJobNumber',
        name: "{{momProductionOrderId_MomProductionOrderId_momJobNumber_aaa97708_0b49}}",
        binding: 'momProductionOrderId.momProductionOrderId_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momProductionOrderId_MomProductionOrderId_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber',
        name: "{{momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_c8af2044_4ef2}}",
        binding: 'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber: FormControl;

}