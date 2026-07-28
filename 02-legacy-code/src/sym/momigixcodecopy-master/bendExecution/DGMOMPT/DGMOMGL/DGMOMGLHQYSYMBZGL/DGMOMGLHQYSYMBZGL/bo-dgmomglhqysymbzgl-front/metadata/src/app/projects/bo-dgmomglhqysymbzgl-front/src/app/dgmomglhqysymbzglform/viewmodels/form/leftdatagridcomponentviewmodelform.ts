
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班组管理',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momTeamCode',
        name: "{{momTeamCode_18bc1ce2_lqh5}}",
        binding: 'momTeamCode',
        updateOn: 'blur',
        defaultI18nValue: '班组编码',
    })
    momTeamCode: FormControl;

    @NgFormControl({
        id: 'momTeamName',
        name: "{{momTeamName_53dabe49_36s3}}",
        binding: 'momTeamName',
        updateOn: 'blur',
        defaultI18nValue: '班组名称',
    })
    momTeamName: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_7f756355_ygj5}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_7f756355_a2u1}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_7f756355_hgzo}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_7f756355_fyt8}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName',
        name: "{{momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_49b3c960_bsss}}",
        binding: 'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '所属工厂',
    })
    momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName',
        name: "{{momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_b6c4227c_ixzn}}",
        binding: 'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName',
        updateOn: 'blur',
        defaultI18nValue: '所属工作中心',
    })
    momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName: FormControl;

    @NgFormControl({
        id: 'momProductionLine.momProductionLine_MomLineName',
        name: "{{momProductionLine_MomProductionLine_MomLineName_6cd81abf_8i7n}}",
        binding: 'momProductionLine.momProductionLine_MomLineName',
        updateOn: 'blur',
        defaultI18nValue: '产线名称',
    })
    momProductionLine_MomProductionLine_MomLineName: FormControl;

}