
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '设备产能详情',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'mominfoCode',
        name: "{{mominfoCode_bec39d23_sl80}}",
        binding: 'mominfoCode',
        updateOn: 'blur',
        defaultI18nValue: '设备编号',
    })
    mominfoCode: FormControl;

    @NgFormControl({
        id: 'momInfoName',
        name: "{{momInfoName_90af0628_nq70}}",
        binding: 'momInfoName',
        updateOn: 'blur',
        defaultI18nValue: '设备名字',
    })
    momInfoName: FormControl;

    @NgFormControl({
        id: 'momInfoMaterial1',
        name: "{{momInfoMaterial1_bc254657_ejcn}}",
        binding: 'momInfoMaterial1',
        updateOn: 'blur',
        defaultI18nValue: '材质1',
    })
    momInfoMaterial1: FormControl;

    @NgFormControl({
        id: 'momInfoMaterial12',
        name: "{{momInfoMaterial12_2597057e_himm}}",
        binding: 'momInfoMaterial12',
        updateOn: 'blur',
        defaultI18nValue: '材质2',
    })
    momInfoMaterial12: FormControl;

    @NgFormControl({
        id: 'momWalkThickness1',
        name: "{{momWalkThickness1_e2a59e12_jdm4}}",
        binding: 'momWalkThickness1',
        updateOn: 'blur',
        defaultI18nValue: '壁厚上限2',
    })
    momWalkThickness1: FormControl;

    @NgFormControl({
        id: 'momWalkThickness2',
        name: "{{momWalkThickness2_b9208aba_3yhu}}",
        binding: 'momWalkThickness2',
        updateOn: 'blur',
        defaultI18nValue: '壁厚下限2',
    })
    momWalkThickness2: FormControl;

    @NgFormControl({
        id: 'momDiameter1',
        name: "{{momDiameter1_5243bc53_y8n4}}",
        binding: 'momDiameter1',
        updateOn: 'blur',
        defaultI18nValue: '直径上限2',
    })
    momDiameter1: FormControl;

    @NgFormControl({
        id: 'momDiameter2',
        name: "{{momDiameter2_99dc93f9_oti3}}",
        binding: 'momDiameter2',
        updateOn: 'blur',
        defaultI18nValue: '直径下限2',
    })
    momDiameter2: FormControl;

    @NgFormControl({
        id: 'momBendingRa',
        name: "{{momBendingRa_cf3d7dbb_qkez}}",
        binding: 'momBendingRa',
        updateOn: 'blur',
        defaultI18nValue: '弯曲半径',
    })
    momBendingRa: FormControl;

    @NgFormControl({
        id: 'momBendingAn',
        name: "{{momBendingAn_9511c290_jijv}}",
        binding: 'momBendingAn',
        updateOn: 'blur',
        defaultI18nValue: '弯曲角度',
    })
    momBendingAn: FormControl;

    @NgFormControl({
        id: 'momStatisticalDi',
        name: "{{momStatisticalDi_a18a1c66_fhhl}}",
        binding: 'momStatisticalDi',
        updateOn: 'blur',
        defaultI18nValue: '统计维度',
    })
    momStatisticalDi: FormControl;

    @NgFormControl({
        id: 'momTactTime',
        name: "{{momTactTime_63e8f9b8_p7vj}}",
        binding: 'momTactTime',
        updateOn: 'blur',
        defaultI18nValue: '生产节拍上下限下限',
    })
    momTactTime: FormControl;

    @NgFormControl({
        id: 'momWorkOrder',
        name: "{{momWorkOrder_a6d29325_dkph}}",
        binding: 'momWorkOrder',
        updateOn: 'blur',
        defaultI18nValue: '工序',
    })
    momWorkOrder: FormControl;

    @NgFormControl({
        id: 'momWalkThickness1UP',
        name: "{{momWalkThickness1UP_92cb0ee9_qkz8}}",
        binding: 'momWalkThickness1UP',
        updateOn: 'blur',
        defaultI18nValue: '壁厚上限1',
    })
    momWalkThickness1UP: FormControl;

    @NgFormControl({
        id: 'momWalkThickness2UP',
        name: "{{momWalkThickness2UP_2091d0aa_qfan}}",
        binding: 'momWalkThickness2UP',
        updateOn: 'blur',
        defaultI18nValue: '壁厚下限1',
    })
    momWalkThickness2UP: FormControl;

    @NgFormControl({
        id: 'momDiameter1UP',
        name: "{{momDiameter1UP_206642fc_eocv}}",
        binding: 'momDiameter1UP',
        updateOn: 'blur',
        defaultI18nValue: '直径上限1',
    })
    momDiameter1UP: FormControl;

    @NgFormControl({
        id: 'momDiameter2UP',
        name: "{{momDiameter2UP_9e037ad6_qq49}}",
        binding: 'momDiameter2UP',
        updateOn: 'blur',
        defaultI18nValue: '直径下限1',
    })
    momDiameter2UP: FormControl;

    @NgFormControl({
        id: 'momTactTimeUP',
        name: "{{momTactTimeUP_ff8c60b2_irm8}}",
        binding: 'momTactTimeUP',
        updateOn: 'blur',
        defaultI18nValue: '生产节拍上下限上限',
    })
    momTactTimeUP: FormControl;

    @NgFormControl({
        id: 'momMaximumlen1',
        name: "{{momMaximumlen1_fa1eab8b_ukj0}}",
        binding: 'momMaximumlen1',
        updateOn: 'blur',
        defaultI18nValue: '长度上限1',
    })
    momMaximumlen1: FormControl;

    @NgFormControl({
        id: 'momMaximumlen2',
        name: "{{momMaximumlen2_2ff00b13_aj8g}}",
        binding: 'momMaximumlen2',
        updateOn: 'blur',
        defaultI18nValue: '长度上限2',
    })
    momMaximumlen2: FormControl;

    @NgFormControl({
        id: 'momMinimumlen1',
        name: "{{momMinimumlen1_313f1f52_73z8}}",
        binding: 'momMinimumlen1',
        updateOn: 'blur',
        defaultI18nValue: '长度下限1',
    })
    momMinimumlen1: FormControl;

    @NgFormControl({
        id: 'momMinimumlen2',
        name: "{{momMinimumlen2_19b3f25c_e92p}}",
        binding: 'momMinimumlen2',
        updateOn: 'blur',
        defaultI18nValue: '长度下限2',
    })
    momMinimumlen2: FormControl;

}