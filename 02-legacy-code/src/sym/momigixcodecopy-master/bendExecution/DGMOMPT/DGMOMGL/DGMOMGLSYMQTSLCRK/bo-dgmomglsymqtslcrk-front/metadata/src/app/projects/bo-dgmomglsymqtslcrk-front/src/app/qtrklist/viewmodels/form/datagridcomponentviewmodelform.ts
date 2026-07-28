
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '其他入库vo',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momDocumentCode',
        name: "{{momDocumentCode_c29d130e_drqh}}",
        binding: 'momDocumentCode',
        updateOn: 'blur',
        defaultI18nValue: '单据编码',
    })
    momDocumentCode: FormControl;

    @NgFormControl({
        id: 'momDocumentTime',
        name: "{{momDocumentTime_e64eb5cd_x9zm}}",
        binding: 'momDocumentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
    })
    momDocumentTime: FormControl;

    @NgFormControl({
        id: 'momWarehouse',
        name: "{{momWarehouse_27c2d0e8_mmb4}}",
        binding: 'momWarehouse',
        updateOn: 'blur',
        defaultI18nValue: '仓库',
    })
    momWarehouse: FormControl;

    @NgFormControl({
        id: 'momDocumentStatus',
        name: "{{momDocumentStatus_7ccfd50b_skoe}}",
        binding: 'momDocumentStatus',
        updateOn: 'change',
        defaultI18nValue: '单据状态',
    })
    momDocumentStatus: FormControl;

    @NgFormControl({
        id: 'momTeamName',
        name: "{{momTeamName_b338b112_u4ia}}",
        binding: 'momTeamName',
        updateOn: 'blur',
        defaultI18nValue: '班组名称',
    })
    momTeamName: FormControl;

    @NgFormControl({
        id: 'momHandledBy',
        name: "{{momHandledBy_9c5fb0df_mvr5}}",
        binding: 'momHandledBy',
        updateOn: 'blur',
        defaultI18nValue: '经手人',
    })
    momHandledBy: FormControl;

    @NgFormControl({
        id: 'momMaterialName',
        name: "{{momMaterialName_9b97ac87_d93u}}",
        binding: 'momMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momMaterialName: FormControl;

    @NgFormControl({
        id: 'momMaterialCode',
        name: "{{momMaterialCode_a1a50c36_6k6f}}",
        binding: 'momMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    momMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMark',
        name: "{{momMark_3a575126_n9nk}}",
        binding: 'momMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momMark: FormControl;

    @NgFormControl({
        id: 'momSpecifications',
        name: "{{momSpecifications_a42e5cbc_zr38}}",
        binding: 'momSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momSpecifications: FormControl;

    @NgFormControl({
        id: 'momUnit',
        name: "{{momUnit_c679e760_why8}}",
        binding: 'momUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
    })
    momUnit: FormControl;

    @NgFormControl({
        id: 'momInspectionCode',
        name: "{{momInspectionCode_bcd66eae_xl6a}}",
        binding: 'momInspectionCode',
        updateOn: 'blur',
        defaultI18nValue: '检验编码',
    })
    momInspectionCode: FormControl;

    @NgFormControl({
        id: 'momPeriodValidity',
        name: "{{momPeriodValidity_393dee1a_zvyo}}",
        binding: 'momPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_f338b9a5_dqg8}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '数量',
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation',
        name: "{{momGoodsAllocation_496823db_7i06}}",
        binding: 'momGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaName',
        name: "{{momReservoirAreaName_711d468f_ys6t}}",
        binding: 'momReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区',
    })
    momReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momIsSpecialUse',
        name: "{{momIsSpecialUse_f7e1726e_kt6w}}",
        binding: 'momIsSpecialUse',
        updateOn: 'blur',
        defaultI18nValue: '是否专用',
    })
    momIsSpecialUse: FormControl;

    @NgFormControl({
        id: 'momBakingCount',
        name: "{{momBakingCount_39e48061_ud5u}}",
        binding: 'momBakingCount',
        updateOn: 'blur',
        defaultI18nValue: '烘焙次数',
    })
    momBakingCount: FormControl;

}