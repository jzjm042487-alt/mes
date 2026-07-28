
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '焊接简图维护',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momDiagram',
        name: "{{momDiagram_0c93eb42_nkqn}}",
        binding: 'momDiagram',
        updateOn: 'blur',
        defaultI18nValue: '简图编号',
    })
    momDiagram: FormControl;

    @NgFormControl({
        id: 'momPipelength',
        name: "{{momPipelength_5b46f853_s7iz}}",
        binding: 'momPipelength',
        updateOn: 'blur',
        defaultI18nValue: '管子长度',
    })
    momPipelength: FormControl;

    @NgFormControl({
        id: 'momGasCutting',
        name: "{{momGasCutting_b2706e88_hi5q}}",
        binding: 'momGasCutting',
        updateOn: 'blur',
        defaultI18nValue: '气割形式',
    })
    momGasCutting: FormControl;

    @NgFormControl({
        id: 'momWeldPos1',
        name: "{{momWeldPos1_9967ae3f_pw8w}}",
        binding: 'momWeldPos1',
        updateOn: 'blur',
        defaultI18nValue: '焊接位置1',
    })
    momWeldPos1: FormControl;

    @NgFormControl({
        id: 'momPitch',
        name: "{{momPitch_1e73ae63_wq94}}",
        binding: 'momPitch',
        updateOn: 'blur',
        defaultI18nValue: '节距',
    })
    momPitch: FormControl;

    @NgFormControl({
        id: 'momSlope',
        name: "{{momSlope_d16337fe_cq0x}}",
        binding: 'momSlope',
        updateOn: 'blur',
        defaultI18nValue: '斜率',
    })
    momSlope: FormControl;

    @NgFormControl({
        id: 'momWeldPos2',
        name: "{{momWeldPos2_b091f18d_rz7o}}",
        binding: 'momWeldPos2',
        updateOn: 'blur',
        defaultI18nValue: '焊接位置2',
    })
    momWeldPos2: FormControl;

    @NgFormControl({
        id: 'momFlatSteelOrientation',
        name: "{{momFlatSteelOrientation_d95e1790_rmym}}",
        binding: 'momFlatSteelOrientation',
        updateOn: 'change',
        defaultI18nValue: '扁钢方位',
    })
    momFlatSteelOrientation: FormControl;

    @NgFormControl({
        id: 'momFlatSteelPost1',
        name: "{{momFlatSteelPost1_1004c533_qakb}}",
        binding: 'momFlatSteelPost1',
        updateOn: 'blur',
        defaultI18nValue: '扁钢位置1',
    })
    momFlatSteelPost1: FormControl;

    @NgFormControl({
        id: 'momFlatSteelPost2',
        name: "{{momFlatSteelPost2_bcd83149_gg5q}}",
        binding: 'momFlatSteelPost2',
        updateOn: 'blur',
        defaultI18nValue: '扁钢位置2',
    })
    momFlatSteelPost2: FormControl;

    @NgFormControl({
        id: 'momISendVal',
        name: "{{momISendVal_0e759f4a_isb9}}",
        binding: 'momISendVal',
        updateOn: 'change',
        defaultI18nValue: '是否传值',
    })
    momISendVal: FormControl;

    @NgFormControl({
        id: 'momDrawNoView',
        name: "{{momDrawNoView_1499efae_pw9q}}",
        binding: 'momDrawNoView',
        updateOn: 'blur',
        defaultI18nValue: '简图id',
    })
    momDrawNoView: FormControl;

}