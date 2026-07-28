
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '机焊产能',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momHeadNumber',
        name: "{{momHeadNumber_25572a09_uf3v}}",
        binding: 'momHeadNumber',
        updateOn: 'blur',
        defaultI18nValue: '7跨组队焊（单机）头数',
    })
    momHeadNumber: FormControl;

    @NgFormControl({
        id: 'momSingleHeadWeldTime',
        name: "{{momSingleHeadWeldTime_00ac0bcb_g9ot}}",
        binding: 'momSingleHeadWeldTime',
        updateOn: 'blur',
        defaultI18nValue: '单头焊接时间(s)',
    })
    momSingleHeadWeldTime: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_195da0d0_d433}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_195da0d0_za8p}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_195da0d0_iwut}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_195da0d0_p2en}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momWallThicknessRange',
        name: "{{momWallThicknessRange_b8ae9ef7_6eua}}",
        binding: 'momWallThicknessRange',
        updateOn: 'blur',
        defaultI18nValue: '壁厚范围',
    })
    momWallThicknessRange: FormControl;

    @NgFormControl({
        id: 'momLineType',
        name: "{{momLineType_2fdd9540_4nde}}",
        binding: 'momLineType',
        updateOn: 'change',
        defaultI18nValue: '线别',
    })
    momLineType: FormControl;

    @NgFormControl({
        id: 'momProcessingType',
        name: "{{momProcessingType_7c6bf68a_8biu}}",
        binding: 'momProcessingType',
        updateOn: 'change',
        defaultI18nValue: '加工类别',
    })
    momProcessingType: FormControl;

    @NgFormControl({
        id: 'outerDiameterRange',
        name: "{{outerDiameterRange_c50141ab_isww}}",
        binding: 'outerDiameterRange',
        updateOn: 'blur',
        defaultI18nValue: '外径范围',
    })
    outerDiameterRange: FormControl;

}