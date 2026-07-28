
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '热处理炉次明细暂存表',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momLayerNumber',
        name: "{{momLayerNumber_fc240c96_5ltg}}",
        binding: 'momLayerNumber',
        updateOn: 'blur',
        defaultI18nValue: '热处理层号',
    })
    momLayerNumber: FormControl;

    @NgFormControl({
        id: 'momXBKId',
        name: "{{momXBKId_e6915b77_o9pq}}",
        binding: 'momXBKId',
        updateOn: 'blur',
        defaultI18nValue: '在制品Id',
    })
    momXBKId: FormControl;

    @NgFormControl({
        id: 'momHeatTreatmentNum',
        name: "{{momHeatTreatmentNum_faf87fc3_d4ny}}",
        binding: 'momHeatTreatmentNum',
        updateOn: 'blur',
        defaultI18nValue: '热处理数量',
    })
    momHeatTreatmentNum: FormControl;

    @NgFormControl({
        id: 'momDispatcherOrderId',
        name: "{{momDispatcherOrderId_8424d199_4wxc}}",
        binding: 'momDispatcherOrderId',
        updateOn: 'blur',
        defaultI18nValue: '派工单Id',
    })
    momDispatcherOrderId: FormControl;

    @NgFormControl({
        id: 'momStyleNumber',
        name: "{{momStyleNumber_b43136a6_905v}}",
        binding: 'momStyleNumber',
        updateOn: 'blur',
        defaultI18nValue: '式样编号',
    })
    momStyleNumber: FormControl;

    @NgFormControl({
        id: 'momDispatcherDetailId',
        name: "{{momDispatcherDetailId_aec20be0_tv0b}}",
        binding: 'momDispatcherDetailId',
        updateOn: 'blur',
        defaultI18nValue: '派工单详情id',
    })
    momDispatcherDetailId: FormControl;

    @NgFormControl({
        id: 'momSpotCheckScreen',
        name: "{{momSpotCheckScreen_619e75ef_kdky}}",
        binding: 'momSpotCheckScreen',
        updateOn: 'change',
        defaultI18nValue: '抽检管屏',
    })
    momSpotCheckScreen: FormControl;

    @NgFormControl({
        id: 'momPosition',
        name: "{{momPosition_a8e7fa98_29oz}}",
        binding: 'momPosition',
        updateOn: 'blur',
        defaultI18nValue: '位置',
    })
    momPosition: FormControl;

    @NgFormControl({
        id: 'momMaterial',
        name: "{{momMaterial_35904f44_2y02}}",
        binding: 'momMaterial',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterial: FormControl;

    @NgFormControl({
        id: 'momSpecifications',
        name: "{{momSpecifications_3173ac7f_pg0v}}",
        binding: 'momSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momSpecifications: FormControl;

    @NgFormControl({
        id: 'jobNumber',
        name: "{{jobNumber_98592b0e_i9ee}}",
        binding: 'jobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    jobNumber: FormControl;

    @NgFormControl({
        id: 'partNumber',
        name: "{{partNumber_da051359_qgq5}}",
        binding: 'partNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件号',
    })
    partNumber: FormControl;

    @NgFormControl({
        id: 'compNumber',
        name: "{{compNumber_cbb7a312_sn6f}}",
        binding: 'compNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    compNumber: FormControl;

    @NgFormControl({
        id: 'batchNo',
        name: "{{batchNo_eb332936_ohke}}",
        binding: 'batchNo',
        updateOn: 'blur',
        defaultI18nValue: '批次号',
    })
    batchNo: FormControl;

    @NgFormControl({
        id: 'materialForm',
        name: "{{materialForm_b5b2b4a8_5ir1}}",
        binding: 'materialForm',
        updateOn: 'blur',
        defaultI18nValue: '物料形式',
    })
    materialForm: FormControl;

    @NgFormControl({
        id: 'isQualified',
        name: "{{isQualified_da2a6143_xn9f}}",
        binding: 'isQualified',
        updateOn: 'change',
        defaultI18nValue: '是否合格',
    })
    isQualified: FormControl;

}